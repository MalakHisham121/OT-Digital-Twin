package org.example.otdigital0twin.model;

import java.io.Serializable;
import java.time.LocalDateTime;
import java.util.Objects;

/**
 * DTO for {@link SensorReading}
 */
public class SensorReadingDto implements Serializable {
    private final long assetId;
    private final double temprature;
    private final double pressure;
    private final LocalDateTime timestamp;

    public SensorReadingDto(long assetId, double temprature, double pressure, LocalDateTime timestamp) {
        this.assetId = assetId;
        this.temprature = temprature;
        this.pressure = pressure;
        this.timestamp = timestamp;
    }
    public SensorReadingDto(SensorReading sensor){
        this.assetId = sensor.getAsset().getId();
        this.temprature = sensor.getTemprature();
        this.pressure = sensor.getPressure();
        this.timestamp = sensor.getTimestamp();

    }

    public long getAssetId() {
        return assetId;
    }

    public double getTemprature() {
        return temprature;
    }

    public double getPressure() {
        return pressure;
    }

    public LocalDateTime getTimestamp() {
        return timestamp;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        SensorReadingDto entity = (SensorReadingDto) o;
        return Objects.equals(this.assetId, entity.assetId) &&
                Objects.equals(this.temprature, entity.temprature) &&
                Objects.equals(this.pressure, entity.pressure) &&
                Objects.equals(this.timestamp, entity.timestamp);
    }

    @Override
    public int hashCode() {
        return Objects.hash(assetId, temprature, pressure, timestamp);
    }

    @Override
    public String toString() {
        return getClass().getSimpleName() + "(" +
                "assetId = " + assetId + ", " +
                "temprature = " + temprature + ", " +
                "pressure = " + pressure + ", " +
                "timestamp = " + timestamp + ")";
    }
}