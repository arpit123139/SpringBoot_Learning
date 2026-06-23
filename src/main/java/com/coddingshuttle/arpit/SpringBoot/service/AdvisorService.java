package com.coddingshuttle.arpit.SpringBoot.service;

import com.coddingshuttle.arpit.SpringBoot.advisor.TokenUsageAdvisor;
import io.qdrant.client.QdrantClient;
import lombok.RequiredArgsConstructor;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.client.advisor.MessageChatMemoryAdvisor;
import org.springframework.ai.chat.client.advisor.SafeGuardAdvisor;
import org.springframework.ai.chat.client.advisor.SimpleLoggerAdvisor;
import org.springframework.ai.chat.client.advisor.vectorstore.QuestionAnswerAdvisor;
import org.springframework.ai.chat.client.advisor.vectorstore.VectorStoreChatMemoryAdvisor;
import org.springframework.ai.chat.memory.ChatMemory;
import org.springframework.ai.vectorstore.SearchRequest;
import org.springframework.ai.vectorstore.VectorStore;
import org.springframework.ai.vectorstore.filter.FilterExpressionBuilder;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.core.io.Resource;

import java.util.List;
import java.util.Map;


@Service
@RequiredArgsConstructor
public class AdvisorService {


    private final ChatClient chatClient;
    private final  VectorStore vectorStore;

    @Autowired
    private  ChatMemory chatMemory;

    public String askAIWithAdvisor(String prompt,String userId)
    {

        FilterExpressionBuilder b = new FilterExpressionBuilder();
        return chatClient.prompt()
                .system("""                 
                    You are an AI assistant called Cody.
                    Greet users with your Name (Cody) and the user name if you know their name.
                    Answer in a friendly, conversational tone.      
                    """)
                .user(prompt)
                .advisors(a->a
                        .advisors(
//                                MessageChatMemoryAdvisor.builder(chatMemory).build(),

                                VectorStoreChatMemoryAdvisor.builder(vectorStore)
                                        .defaultTopK(4)
                                        .build(),

                                QuestionAnswerAdvisor.builder(vectorStore)
                                        .searchRequest(SearchRequest.builder()
                                                .filterExpression(b.eq("file_name","faq.pdf").build())
                                                .topK(4)
                                                .build())
                                        .build(),
                                new SafeGuardAdvisor(List.of("Politics")),
                                new TokenUsageAdvisor()

                        )
                        .param( chatMemory.CONVERSATION_ID,userId)
                )
                .call()
                .content();
    }






}
