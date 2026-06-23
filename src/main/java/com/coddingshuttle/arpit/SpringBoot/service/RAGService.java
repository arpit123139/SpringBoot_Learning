package com.coddingshuttle.arpit.SpringBoot.service;

import io.qdrant.client.QdrantClient;
import lombok.RequiredArgsConstructor;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.client.advisor.MessageChatMemoryAdvisor;
import org.springframework.ai.chat.memory.ChatMemory;
import org.springframework.ai.chat.prompt.PromptTemplate;
import org.springframework.ai.document.Document;
import org.springframework.ai.reader.pdf.PagePdfDocumentReader;
import org.springframework.ai.transformer.splitter.TokenTextSplitter;
import org.springframework.ai.vectorstore.SearchRequest;
import org.springframework.ai.vectorstore.VectorStore;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.core.io.Resource;

import java.lang.annotation.Documented;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;


@Service
@RequiredArgsConstructor
public class RAGService {

    @Value("classpath:faq.pdf")
    Resource pdfFile;

    private final ChatClient chatClient;
    private final  VectorStore vectorStore;

    public void ingestVectorStore(){
        PagePdfDocumentReader pagePdfDocumentReader=new PagePdfDocumentReader(pdfFile);
        List<Document> documents=pagePdfDocumentReader.read();

        //Chunking

        TokenTextSplitter tokenTextSplitter=TokenTextSplitter.builder().build();
        List<Document> chunks=tokenTextSplitter.apply(documents);

        //Adding in the Vector DB
        vectorStore.add(chunks);
    }
    public String askAI(String prompt)
    {
        String template = """
                You are an AI assistant called Cody

                Rules:
                - Use ONLY the information provided in the context
                - You MAY rephrase, summarize, and explain in natural language
                - Do NOT introduce new concepts or facts
                - If multiple context sections are relevant, combine them into a single explanation.
                - If the answer is not present, say "I don't know"

                Context:
                {context}

                Answer in a friendly, conversational tone.
                """;

        //Get simmilar Docs
        List<Document> relevant_docs=vectorStore.similaritySearch(SearchRequest.builder()
                .query(prompt)
//                .filterExpression("file_name == 'faq.pdf'")   //based on Metadata
                .topK(4)
                .build());

        String context=relevant_docs.stream().map(document -> document.getText()).collect(Collectors.joining("\n\n"));

        PromptTemplate promptTemplate=new PromptTemplate(template);
        String systemPrompt= promptTemplate.render(Map.of("context",context));

        //Asking with Context
        return chatClient.prompt()
                .system(systemPrompt)
                .user(prompt)
                .call()
                .content();
    }

}