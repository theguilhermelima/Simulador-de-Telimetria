package com.industrial.telemetry.simulator.model;

import java.time.Instant;

public class TelemetryData {
    private String machineId;
    private double temperature;
    private double powerConsumption;
    private double vibration;
    private Instant timestamp;

    public TelemetryData(
        String machineId,
        double temperature,
        double powerConsumption,
        double vibration) {
        this.machineId = machineId;
        this.temperature = temperature;
        this.powerConsumption = powerConsumption;
        this.vibration = vibration;
        this.timestamp = Instant.now();
    }

    public String getMachineId() {
        return machineId;
    }

    public double getTemperature() {
        return temperature;
    }

    public double getPowerConsumption() {
        return powerConsumption;
    }

    public double getVibration() {
        return vibration;
    }

    public Instant getTimestamp() {
        return timestamp;
    }
}
