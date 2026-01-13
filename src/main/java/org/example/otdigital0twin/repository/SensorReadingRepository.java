package org.example.otdigital0twin.repository;

import org.example.otdigital0twin.model.SensorReading;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;

import java.util.Optional;

public interface SensorReadingRepository extends JpaRepository<SensorReading, Long>, JpaSpecificationExecutor<SensorReading> {


    // get latest reading for specific asset
    Optional<SensorReading> findTopByAssetIdOrderByTimestampDesc(long assetID);
}