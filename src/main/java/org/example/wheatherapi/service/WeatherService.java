package org.example.wheatherapi.service;

import org.example.wheatherapi.DTO.WeatherResponse;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.Map;

@Service
public class WeatherService {

    @Value("${weather.api.key}")
    private String apiKey;

    @Value("${weather.api.url}")
    private String apiUrl;

    public WeatherResponse  getWeather(String city){
        String url = apiUrl + "?q=" + city + "&appid=" + apiKey + "&units=metric";

        RestTemplate restTemplate = new RestTemplate();
        Map response = restTemplate.getForObject(url, Map.class);

        Map main = (Map) response.get("main");
        double temp = (double) main.get("temp");
        int humidity = (int) main.get("humidity");

        String cityName = (String) response.get("name");

        var weatherArray = (java.util.List<Map>) response.get("weather");
        String description = (String) weatherArray.get(0).get("description");

        return new WeatherResponse(cityName, temp, humidity, description);
    }

}
