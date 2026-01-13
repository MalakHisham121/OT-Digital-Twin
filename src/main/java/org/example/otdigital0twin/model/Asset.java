package org.example.otdigital0twin.model;

import jakarta.persistence.*;
import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.type.SqlTypes;

@Entity

public class Asset {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;

    public long getId() {
        return id;
    }

    public AssetType getType() {
        return type;
    }

    public void setType(AssetType type) {
        this.type = type;
    }

    public Assetstatus getStatus() {
        return status;
    }

    public void setStatus(Assetstatus status) {
        this.status = status;
    }

    private String name;
    @Enumerated(EnumType.STRING)
    private AssetType type;
    @Enumerated(EnumType.STRING)
    private Assetstatus status =  Assetstatus.STOPPED;

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

}