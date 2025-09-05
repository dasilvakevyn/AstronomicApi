package com.kevyn_da_silva.astronomicapi.repository;

import com.kevyn_da_silva.astronomicapi.model.Exoplanet;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository

public interface ExoplanetRepository extends JpaRepository<Exoplanet, String> {

}
