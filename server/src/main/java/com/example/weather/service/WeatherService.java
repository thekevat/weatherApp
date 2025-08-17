package com.example.weather.service;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.util.UriComponentsBuilder;

import java.io.IOException;
import java.util.LinkedHashMap;
import java.util.Map;

@Service
public class WeatherService {

    @Value("${openweather.api.key:}")
    private String apiKey;

    private final RestTemplate restTemplate = new RestTemplate();
    private final ObjectMapper mapper = new ObjectMapper();

    public Map<String, Object> getCurrentWeather(String city) throws IOException {
        if (apiKey == null || apiKey.isBlank()) {
            throw new IllegalArgumentException("Missing OpenWeather API key. Set env OWM_API_KEY or property openweather.api.key.");
        }

        String url = UriComponentsBuilder.fromHttpUrl("https://api.openweathermap.org/data/2.5/weather")
                .queryParam("q", city)
                .queryParam("appid", apiKey)
                .queryParam("units", "metric")
                .toUriString();

        String json = restTemplate.getForObject(url, String.class);
        JsonNode node = mapper.readTree(json);

        if (node.has("cod") && !node.get("cod").asText().equals("200")) {
            String msg = node.has("message") ? node.get("message").asText() : "API error";
            throw new IllegalArgumentException("OpenWeather error: " + msg);
        }

        Map<String, Object> result = new LinkedHashMap<>();
        result.put("city", node.path("name").asText());
        result.put("country", node.path("sys").path("country").asText());
        result.put("temp", node.path("main").path("temp").asDouble());
        result.put("feelsLike", node.path("main").path("feels_like").asDouble());
        result.put("humidity", node.path("main").path("humidity").asInt());
        result.put("windSpeed", node.path("wind").path("speed").asDouble());
        JsonNode weather0 = node.path("weather").isArray() && node.path("weather").size() > 0 ? node.path("weather").get(0) : null;
        if (weather0 != null) {
            result.put("description", weather0.path("description").asText());
            result.put("icon", weather0.path("icon").asText());
        }
        return result;
    }
}
