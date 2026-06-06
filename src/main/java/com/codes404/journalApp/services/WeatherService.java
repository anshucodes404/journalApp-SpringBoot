package com.codes404.journalApp.services;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpMethod;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;

import com.codes404.journalApp.api.response.WeatherResponse;
import com.codes404.journalApp.cache.AppCache;

import lombok.NonNull;

@Component
public class WeatherService {

    @Value("${weather.api.key}")
    private String apiKey;

    @Autowired
    private RestTemplate restTemplate;

    @Autowired
    private AppCache appCache;

    @Autowired
    private RedisService redisService;

    @SuppressWarnings("null")
    public WeatherResponse getWeather(String city) {

        WeatherResponse weatherResponse = redisService.get("weather_of_" + city, WeatherResponse.class);

        if(weatherResponse != null) {
            return weatherResponse;
        } else {
            @NonNull
            String finalApi = appCache.appCache.get("weather_api").replace("<apiKey>", apiKey).replace("<city>", city);
    
            ResponseEntity<WeatherResponse> res = restTemplate.exchange(finalApi, HttpMethod.GET, null, WeatherResponse.class);
            
            WeatherResponse body = res.getBody();
            if(res != null){
                redisService.set("weather_of_" + city, body, 300l);
            }

            return body;

        }


    }
    
}
