package com.kevyn_da_silva.astronomicapi.service;

import com.kevyn_da_silva.astronomicapi.model.CloseApproachData;
import com.kevyn_da_silva.astronomicapi.repository.CloseApproachDataRepository;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;

import java.util.List;

@Service

public class CometService {

    private final WebClient webClient;
    private final CloseApproachDataRepository repository;

    public CometService(CloseApproachDataRepository repository) {
        this.repository = repository;
        this.webClient = WebClient.builder()
                .baseUrl("https://ssd-api.jpl.nasa.gov/cad.api")
                .build();
    }

    public List<CloseApproachData> getCometCloseApproachesByYear(int year) {
        String url = "?s-body=Comet&body=Earth&date-min=" + year + "-01-01&date-max=" + year + "-12-31";

        List<CloseApproachData> comets = webClient.get()
                .uri(url)
                .retrieve()
                .bodyToFlux(CloseApproachData.class)
                .collectList()
                .block();

        return repository.saveAll(comets);
    }
}
