package org.example.otdigital0twin.controller;

import org.example.otdigital0twin.model.AssetDto;
import org.example.otdigital0twin.model.AssetType;
import org.example.otdigital0twin.service.AssetService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/assets")
@CrossOrigin(origins = "http://localhost:4200")
public class AssetController {
    private final AssetService assetService;

    public AssetController(AssetService assetService) {
        this.assetService = assetService;
    }

    @PostMapping("/create")
    public ResponseEntity<AssetDto> addAsset(@RequestBody AssetDto assetDto){
        return new ResponseEntity<>(assetService.createAsset(assetDto), HttpStatus.CREATED);

    }

    @GetMapping
    public ResponseEntity<List<AssetDto>> getAll(){
        return new ResponseEntity<>(assetService.getAllAssets(),HttpStatus.OK);
    }

    @GetMapping("/{Assetid}")
    public ResponseEntity<Optional<AssetDto>> getAssetByAssetid(@PathVariable("Assetid") long Assetid){

    return new ResponseEntity<>(assetService.getByID(Assetid),HttpStatus.OK);

    }








}
