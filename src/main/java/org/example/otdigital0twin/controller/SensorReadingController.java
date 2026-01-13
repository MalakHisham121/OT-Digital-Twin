package org.example.otdigital0twin.controller;

import org.example.otdigital0twin.model.SensorReading;
import org.example.otdigital0twin.model.SensorReadingDto;
import org.example.otdigital0twin.service.SensorReadingService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/reading")
public class SensorReadingController {
    private SensorReadingService sensorReadingService;

    SensorReadingController(SensorReadingService sensor){
        this.sensorReadingService = sensor;
    }

    @GetMapping("/latest/{assetId}")
    public ResponseEntity<SensorReadingDto> getLatestReading(@PathVariable long assetId){
        SensorReadingDto sensorReadingDto = sensorReadingService.getLatestReading(assetId);
        if(sensorReadingDto!=null)
            return new ResponseEntity<>(sensorReadingDto, HttpStatus.OK);
        return ResponseEntity.notFound().build();
    }
}
