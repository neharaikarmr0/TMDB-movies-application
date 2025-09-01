package com.spring.movies.service;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

@Service
public class TMDBService {

    @Value("${tmdb.api.key}")
    private String apiKey;

    @Value("${tmdb.base.url}")
    private String baseUrl;

    private final RestTemplate restTemplate = new RestTemplate();

    public String getNowPlaying() {
        String url = baseUrl + "/movie/now_playing?api_key=" + apiKey;
        return restTemplate.getForObject(url, String.class);
    }

    public String getPopular() {
        String url = baseUrl + "/movie/popular?api_key=" + apiKey;
        return restTemplate.getForObject(url, String.class);
    }

    public String getTopRated() {
        String url = baseUrl + "/movie/top_rated?api_key=" + apiKey;
        return restTemplate.getForObject(url, String.class);
    }

    public String getUpcoming() {
        String url = baseUrl + "/movie/upcoming?api_key=" + apiKey;
        return restTemplate.getForObject(url, String.class);
    }
}

