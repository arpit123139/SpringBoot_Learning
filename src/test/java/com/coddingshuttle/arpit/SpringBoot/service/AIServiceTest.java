package com.coddingshuttle.arpit.SpringBoot.service;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
public class AIServiceTest {

    @Autowired
    private AIservice aIservice;


//    @Test
//    public void testGetJoke(){
//        System.out.println( aIservice.getJonke("Dog"));
//    }

//    @Test
//    public void getEmbedding(){
//        var embed=aIservice.getEmbedding("This is a text");
//        System.out.println( embed.length);
//        for(float x:embed){
//            System.out.print(x+" ");
//        }
//
//    }

    @Test
    public void embeddVectoe(){
        aIservice.ingestDataToVectorStore("Hello How are you");
    }

}
