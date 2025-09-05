package com.kevyn_da_silva.astronomicapi.repository;

import com.kevyn_da_silva.astronomicapi.model.CloseApproachData;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository

public interface CloseApproachDataRepository extends JpaRepository<CloseApproachData, String> {

}
