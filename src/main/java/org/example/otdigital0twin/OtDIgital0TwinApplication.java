package org.example.otdigital0twin;

import org.example.otdigital0twin.model.Asset;

import java.util.Arrays;
import java.util.Optional;
import org.example.otdigital0twin.repository.AssetRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.example.otdigital0twin.model.AssetType;
import org.example.otdigital0twin.model.Assetstatus;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.scheduling.annotation.EnableScheduling;

@EnableScheduling
@SpringBootApplication
public class OtDIgital0TwinApplication {

	public static void main(String[] args) {
		SpringApplication.run(OtDIgital0TwinApplication.class, args);
	}

	@Bean
	public CommandLineRunner setup(AssetRepository assetRepository){
		 return args -> {
			 Asset asset1 = new Asset();
			 asset1.setName("Pump 1");
			 asset1.setType(AssetType.PUMP);
			 asset1.setStatus(Assetstatus.RUNNING);
			 Asset asset2 = new Asset();
			 asset2.setName("Motor 1");
			 asset2.setType(AssetType.MOTOR);
			 asset2.setStatus(Assetstatus.ALARM);
			 Asset asset3 = new Asset();
			 asset3.setName("Conveyor 1");
			 asset3.setType(AssetType.CONVEYOR);
			 asset3.setStatus(Assetstatus.STOPPED);
			 assetRepository.saveAll(Arrays.asList(asset1, asset2, asset3));
		 };
	}
}
