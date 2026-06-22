package com.coddingshuttle.arpit.SpringBoot.config;

import io.qdrant.client.QdrantClient;
import io.qdrant.client.QdrantGrpcClient;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class AIConfig {

    @Bean
    public ChatClient chatClient(ChatClient.Builder builder){
        return builder.build();
    }

//    @Bean
//    public QdrantClient qdrantClient() {
//        QdrantGrpcClient.Builder grpcClientBuilder =
//                QdrantGrpcClient.newBuilder(
//                        "21ce4aa7-21de-46eb-951c-5306137ea9a7.eu-west-2-0.aws.cloud.qdrant.io",
//                        6334,
//                        true
//        );
//        grpcClientBuilder.withApiKey("eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9.eyJhY2Nlc3MiOiJtIiwic3ViamVjdCI6ImFwaS1rZXk6ZGQ2ZmQ2MjEtZjFkOS00NjlmLTg4MzUtYzIzYzE0YzhjMjZlIn0.9ZVJyy-Grp0nTsyUAP1fYSRugUlf9tPJPndZRFXX2RE");
//
//        return new QdrantClient(grpcClientBuilder.build());
//    }
}
