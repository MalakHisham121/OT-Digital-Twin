package org.example.otdigital0twin.service;

import org.example.otdigital0twin.repository.AssetRepository;
import org.example.otdigital0twin.repository.SensorReadingRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class SimulationService {
    @Autowired
    private AssetRepository assetrepo;
    @Autowired
    private SensorReadingRepository readingrepo;


}
