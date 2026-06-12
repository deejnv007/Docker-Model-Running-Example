package com.example.dockerModel.tool;

import org.springframework.ai.tool.annotation.Tool;
import org.springframework.ai.tool.annotation.ToolParam;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;

import java.util.Map;

@Service
public class WeatherTool {

    private RestClient  restClient;

    public WeatherTool(RestClient restClient) {
        this.restClient = restClient;
    }

    @Value("${app.weather.api-key}")
    private String weatherApiKey;

    @Tool(description = "Get weather information for a given city")
    public String getWeatherByCity(@ToolParam(description = "The city for which to get weather information") String city) {
        System.out.println("Get the weather detail of given city");
        var response = restClient.get()
                .uri(builder -> builder.path("/current.json")
                        .queryParam("key", weatherApiKey)
                        .queryParam("q", city)
                        .build())
                .retrieve()
                .body(new ParameterizedTypeReference<Map<String, Object>>() {
                });

        return response.toString();
    }

}
