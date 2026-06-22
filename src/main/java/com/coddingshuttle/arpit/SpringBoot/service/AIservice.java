package com.coddingshuttle.arpit.SpringBoot.service;

import com.coddingshuttle.arpit.SpringBoot.dto.joke;
import lombok.RequiredArgsConstructor;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.document.Document;
import org.springframework.ai.embedding.EmbeddingModel;
import org.springframework.ai.vectorstore.SearchRequest;
import org.springframework.ai.vectorstore.VectorStore;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class AIservice {

    private final ChatClient chatClient;
    private final EmbeddingModel embeddingModel;
    private final VectorStore vectorStore;

    public float[] getEmbedding(String text){
        return embeddingModel.embed(text);
    }
    public String getJonke(String topic){
       var response= chatClient.prompt()
                .user("Give me the joke on the topic: "+topic)
                .call()
                .entity(joke.class);

       return response.text();
    }

    public void ingestDataToVectorStore(String test){
        Document document=new Document(test);
        vectorStore.add(List.of(document));

    }

    public void simmilaritySearch(String test){
        Document document=new Document(test);
        vectorStore.add(List.of(document));
        vectorStore.similaritySearch(SearchRequest.builder()
                        .query("What is my name")
                        .topK(2)  // top 2 element
                .build());

    }

    public String askAI(String prompt){
        return chatClient.prompt()
                .user(prompt)
                .call()
                .content();
    }
}
