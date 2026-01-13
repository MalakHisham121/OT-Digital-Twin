package org.example.otdigital0twin.service;

import org.example.otdigital0twin.model.Asset;
import org.example.otdigital0twin.model.Assetstatus;
import org.example.otdigital0twin.model.SensorReading;
import org.example.otdigital0twin.repository.AssetRepository;
import org.example.otdigital0twin.repository.SensorReadingRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class SimulationService {
    @Autowired
    private AssetRepository assetrepo;
    @Autowired
    private SensorReadingRepository readingrepo;
    @Scheduled(fixedRate = 60000) // run every mintue
    public void run (){
        List<Asset> assets = assetrepo.findAll();
        for(Asset current :assets){
            SensorReading s = new SensorReading();
            s.setAsset(current);
            double minT =0 , maxT =100 ;
            if(current.getStatus().equals(Assetstatus.STOPPED)){
                minT = 15;
                maxT = 40;
            }
            else if(current.getStatus().equals(Assetstatus.RUNNING)){
                minT = 60 ;
                maxT = 80;            }
            else {
                minT = 90;
                maxT = 105;
            }

            s.setTemprature( minT + (Math.random()*(maxT-minT))); // range between 0 - 100
            s.setPressure(30 + Math.random()*90 ); // range between 30 and 120
            readingrepo.save(s);
        }

    }

}
