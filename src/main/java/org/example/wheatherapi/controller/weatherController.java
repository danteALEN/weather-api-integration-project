package org.example.wheatherapi.controller;

import org.example.wheatherapi.DTO.WeatherResponse;
import org.example.wheatherapi.service.WeatherService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/weather")
@CrossOrigin(origins = "http://localhost:3000")
public class weatherController {

    private final WeatherService weatherService;

    public weatherController(WeatherService weatherService) {
        this.weatherService = weatherService;
    }

    @GetMapping
    public WeatherResponse getWeather(@RequestParam String city) {
        return weatherService.getWeather(city);
    }


}
