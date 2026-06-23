package com.coddingshuttle.arpit.SpringBoot.tools;

import org.springframework.ai.tool.annotation.Tool;
import org.springframework.ai.tool.annotation.ToolParam;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Service;

@Component
public class TravellingTools {

    @Tool(description = "Get the weather of a city")
    public String getWeather(@ToolParam(description = "City name for which to get the weather information") String city) {
        return switch (city) {
            case "Delhi" -> "Sunny, 26 Degrees";
            case "London" -> "Cloudy, 2 Degrees";
            default -> "Cannot identify the city";
        };
    }
}
