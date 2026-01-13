package org.example.otdigital0twin.model;

import jakarta.persistence.*;
import java.time.LocalDateTime;
import org.example.otdigital0twin.model.Asset;
import org.hibernate.annotations.CreationTimestamp;
@Entity
public class SensorReading {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;


    public Asset getAsset() {
        return asset;
    }

    public void setAsset(Asset asset) {
        this.asset = asset;
    }

    public double getTemprature() {
        return temprature;
    }

    public void setTemprature(double temprature) {
        this.temprature = temprature;
    }

    public double getPressure() {
        return pressure;
    }

    public void setPressure(double pressure) {
        this.pressure = pressure;
    }

    public LocalDateTime getTimestamp() {
        return timestamp;
    }

    public void setTimestamp(LocalDateTime timestamp) {
        this.timestamp = timestamp;
    }

    @ManyToOne
    @JoinColumn(name="assetId",referencedColumnName = "id")
    private Asset asset;

    private double temprature;

    private double pressure;

    @CreationTimestamp
    private LocalDateTime timestamp;



    public long getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

}