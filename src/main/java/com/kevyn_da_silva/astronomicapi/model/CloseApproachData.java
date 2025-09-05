package com.kevyn_da_silva.astronomicapi.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import lombok.Data;
import lombok.NoArgsConstructor;
import com.fasterxml.jackson.annotation.JsonProperty;

@Entity
@Data
@NoArgsConstructor

public class CloseApproachData {
    @Id
    @JsonProperty("des")
    private String designation;

    @JsonProperty("cd")
    private String closeAprroachDate;

    @JsonProperty("dist")
    private String distanceInAu;

    @JsonProperty("v_rel")
    private String relativeVelocity;

    @JsonProperty("h")
    private String absoluteMagnitude;
}
