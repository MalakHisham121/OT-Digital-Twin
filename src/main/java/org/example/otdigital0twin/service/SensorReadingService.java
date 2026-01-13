package org.example.otdigital0twin.service;

import org.example.otdigital0twin.model.SensorReading;
import org.example.otdigital0twin.model.SensorReadingDto;
import org.example.otdigital0twin.repository.SensorReadingRepository;
import org.springframework.stereotype.Service;

import java.util.Optional;
@Service
public class SensorReadingService {
    private  final SensorReadingRepository sensorReadingRepository;
    SensorReadingService(SensorReadingRepository sensor){
        this.sensorReadingRepository = sensor;
    }
    public SensorReadingDto getLatestReading(long assetId){
        Optional<SensorReading> sensorReading =sensorReadingRepository.findTopByAssetIdOrderByTimestampDesc(assetId);
        if(sensorReading.isPresent())
            return new SensorReadingDto(sensorReading.get());
        return null;

    }
}
