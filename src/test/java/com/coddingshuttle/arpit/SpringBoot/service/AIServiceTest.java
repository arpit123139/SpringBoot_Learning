package com.coddingshuttle.arpit.SpringBoot.service;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
public class AIServiceTest {

    @Autowired
    private AdvisorService advisorService;

//    @Test
//    public void embeddVectoe(){
//    }
//
//    @Test
//    public void ongestDoc(){
//
//        ragService.ingestVectorStore();
//    }
    @Test
    public void askAI(){

        System.out.println(advisorService.askAIWithAdvisor("""
                        How can I connect to discord
                        """,
                "123"));
    }

}
