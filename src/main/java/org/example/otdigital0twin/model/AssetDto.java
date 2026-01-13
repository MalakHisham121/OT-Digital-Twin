package org.example.otdigital0twin.model;

import java.io.Serializable;
import java.util.Objects;

/**
 * DTO for {@link Asset}
 */
public class AssetDto implements Serializable {
    private final String name;
    private final AssetType type;

    private  Assetstatus status  = Assetstatus.STOPPED;


    public AssetDto(String name, AssetType type) {
        this.name = name;
        this.type = type;


    }
    public AssetDto(Asset asset){
        this.name = asset.getName();
        this.type = asset.getType();
        if(asset.getStatus()!=null)
            this.status = asset.getStatus();

    }

    public String getName() {
        return name;
    }

    public AssetType getType() {
        return type;
    }

    public Assetstatus getStatus() {
        return status;
    }
}