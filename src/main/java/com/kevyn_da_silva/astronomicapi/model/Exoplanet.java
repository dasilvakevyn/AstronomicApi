package com.kevyn_da_silva.astronomicapi.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import lombok.Data;
import lombok.NoArgsConstructor;
import com.fasterxml.jackson.annotation.JsonProperty;

@Entity
@Data
@NoArgsConstructor

public class Exoplanet {
    @Id
    @JsonProperty("pl_name")
    private String name;

    @JsonProperty("pl_rade")
    private double radius;

    @JsonProperty("pl_masse")
    private double mass;

    @JsonProperty("st_spectype")
    private String StarType;

    @JsonProperty("disc_pubdate")
    private String DiscoverYear;
}
