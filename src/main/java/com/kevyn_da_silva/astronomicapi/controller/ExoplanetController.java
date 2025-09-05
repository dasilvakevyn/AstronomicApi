package com.kevyn_da_silva.astronomicapi.controller;

import com.kevyn_da_silva.astronomicapi.model.Exoplanet;
import com.kevyn_da_silva.astronomicapi.service.ExoplanetService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/v1/exoplanets")

public class ExoplanetController {

    private final ExoplanetService exoplanetService;

    public ExoplanetController(ExoplanetService exoplanetService) {
        this.exoplanetService = exoplanetService;
    }

    @GetMapping("/discovered/{year}")
    public List<Exoplanet> getExoplanetsByYear(@PathVariable int year) {
        return exoplanetService.getExoplanetsByYear(year);
    }
}
