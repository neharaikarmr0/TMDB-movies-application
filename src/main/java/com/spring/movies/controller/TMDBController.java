package com.spring.movies.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import com.spring.movies.service.TMDBService;

@RestController
public class TMDBController {

    private final TMDBService tmdbService;

    public TMDBController(TMDBService tmdbService) {
        this.tmdbService = tmdbService;
    }

    @GetMapping("/movies/now-playing")
    public String nowPlaying() {
    	System.out.println("Now-playing");
        return tmdbService.getNowPlaying();
    }

    @GetMapping("/movies/popular")
    public String popular() {
        return tmdbService.getPopular();
    }

    @GetMapping("/movies/top-rated")
    public String topRated() {
        return tmdbService.getTopRated();
    }

    @GetMapping("/movies/upcoming")
    public String upcoming() {
        return tmdbService.getUpcoming();
    }
}

