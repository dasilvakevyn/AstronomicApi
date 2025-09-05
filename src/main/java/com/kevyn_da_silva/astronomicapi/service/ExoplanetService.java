package com.kevyn_da_silva.astronomicapi.service;

import com.kevyn_da_silva.astronomicapi.model.Exoplanet;
import com.kevyn_da_silva.astronomicapi.repository.ExoplanetRepository;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;

import java.util.List;
import java.util.stream.Collectors;

@Service

public class ExoplanetService {
    @Value("${FxT6eNYIOGgpqsC5vrDqEcxzXOLiq20bTtf1A3hf}")
    private String apiKey;

    private final WebClient webClient;
    private final ExoplanetRepository repository;

    public ExoplanetService(ExoplanetRepository repository) {
        this.repository = repository;
        this.webClient = WebClient.builder()
                .baseUrl("https://exoplanetarchive.ipac.caltech.nasa.gov/TAP/sync")
                .build();
    }

    public List<Exoplanet> getExoplanetsByYear(int year) {
        String query = "https://exoplanetarchive.ipac.caltech.nasa.gov/TAP/sync";

        List<Exoplanet> exoplanets = webClient.get()
                .uri(uriBuilder -> uriBuilder.queryParam("query", query)
                        .queryParam("format", "json")
                        .build())
                .retrieve()
                .bodyToFlux(Exoplanet.class)
                .collectList()
                .block();

        return repository.saveAll(exoplanets);
    }
}
