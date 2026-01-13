package org.example.otdigital0twin.service;

import org.example.otdigital0twin.model.Asset;
import org.example.otdigital0twin.model.AssetDto;
import org.example.otdigital0twin.model.Assetstatus;
import org.example.otdigital0twin.repository.AssetRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Optional;
import java.util.ArrayList;
import java.util.List;

@Service
public class AssetService {

    private final AssetRepository assetRepository;

    public AssetService(AssetRepository assetRepository) {
        this.assetRepository = assetRepository;
    }

    public AssetDto createAsset(AssetDto assetDto){
        Asset asset = new Asset();
        asset.setName(assetDto.getName());
        asset.setType(assetDto.getType());

        assetRepository.save(asset);

        return new AssetDto(asset.getName(),asset.getType());

    }

    public List<AssetDto> getAllAssets(){

        List<Asset> assets = assetRepository.findAll();
        List<AssetDto> assetDtoList  = new ArrayList<>();
        for(Asset asset : assets){

            assetDtoList.add(new AssetDto(asset.getName(), asset.getType()));
        }
        return assetDtoList;

    }

    public Optional<AssetDto> getByID(Long id){

        return assetRepository.findById(id).map(asset -> new AssetDto(asset));

    }


}
