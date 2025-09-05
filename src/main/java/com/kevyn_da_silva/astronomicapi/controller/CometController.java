package com.kevyn_da_silva.astronomicapi.controller;

import com.kevyn_da_silva.astronomicapi.model.CloseApproachData;
import com.kevyn_da_silva.astronomicapi.service.CometService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/v1/comets")

public class CometController {

    private final CometService cometService;

    public CometController(CometService cometService) {
        this.cometService = cometService;
    }

    @GetMapping("/passings/{year}")
    public List<CloseApproachData> getCometCloseApproachesByYear(@PathVariable int year) {
        return cometService.getCometCloseApproachesByYear(year);
    }
}
