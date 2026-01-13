package org.example.otdigital0twin.controller;

import org.example.otdigital0twin.model.SensorReading;
import org.example.otdigital0twin.model.SensorReadingDto;
import org.example.otdigital0twin.service.SensorReadingService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/reading")
@CrossOrigin(origins = "http://localhost:4200")
public class SensorReadingController {
    private SensorReadingService sensorReadingService;

    SensorReadingController(SensorReadingService sensor){
        this.sensorReadingService = sensor;
    }

    @GetMapping("/latest/{assetId}")
    public ResponseEntity<SensorReadingDto> getLatestReading(@PathVariable("assetId") long assetId){
        SensorReadingDto sensorReadingDto = sensorReadingService.getLatestReading(assetId);
        if(sensorReadingDto!=null)
            return new ResponseEntity<>(sensorReadingDto, HttpStatus.OK);
        return ResponseEntity.notFound().build();
    }
}
