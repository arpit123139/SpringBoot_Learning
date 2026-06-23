package com.coddingshuttle.arpit.SpringBoot.controller;

import com.coddingshuttle.arpit.SpringBoot.tools.FlightBookingTools;
import com.coddingshuttle.arpit.SpringBoot.tools.TravellingTools;
import lombok.RequiredArgsConstructor;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.memory.ChatMemory;
import org.springframework.ai.chat.prompt.PromptTemplate;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequiredArgsConstructor
public class ChaController {


    private final ChatClient chatClient;
    private final TravellingTools travellingTools;
    private final FlightBookingTools flightBookingTools;

    @PostMapping("/chat/{userId}")
    public String chat(@RequestBody String message , @PathVariable String userId){


        PromptTemplate promptTemplate=new PromptTemplate("""
            You are a friendly flight booking assistant.
            Use the available tools to create, view, or update bookings.
            
            IMPORTANT: The current user's ID is {userId}.
            When calling tools that require a userId, ALWAYS use this exact value.
            """);

        String systemPrompt=promptTemplate.render(Map.of("userId",userId));

       return  chatClient.prompt()
                .system(systemPrompt)
                .user(message)
               .tools(flightBookingTools,travellingTools)
                .call()
                .content();

    }

}
