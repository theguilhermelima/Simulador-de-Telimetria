package com.industrial.telemetry.simulator.model;

import java.util.Random;

public class Machine {
    private final String id;
    private double temperature;
    private double powerConsumption;
    private double vibration;

    private final Random random = new Random();

    public Machine(String id) {
        this.id = id;

        // Valores iniciais reais
        this.temperature = 60 + random.nextDouble() * 20; // 60–80 °C
        this.powerConsumption = 100 + random.nextDouble() * 50; // 100–150 kW
        this.vibration = 1 + random.nextDouble() * 2; // 1–3 mm/s
    }

    // Suavizando os dados
    public void update() {
        // pequenas variações (ruído)
        temperature += randomDelta(temperature, 0.02);
        powerConsumption += randomDelta(powerConsumption, 0.03);
        vibration += randomDelta(vibration, 0.05);

        // limites físicos (clamp)
        temperature = clamp(temperature, 40, 120);
        powerConsumption = clamp(powerConsumption, 80, 200);
        vibration = clamp(vibration, 0.5, 10);
    }

    private double randomDelta(double base, double variationPercent) {
        double maxDelta = base * variationPercent;
        return (random.nextDouble() * 2 - 1) * maxDelta;
    }

    private double clamp(double value, double min, double max) {
        return Math.max(min, Math.min(max, value));
    }


    // Exportando dados
    public String getId() { return id; }

    public double getTemperature() { return temperature; }

    public double getPowerConsumption() { return powerConsumption; }

    public double getVibration() { return vibration; }

    // Chamando TelemetryData
    public TelemetryData generateTelemetry() {
        update();

        return new TelemetryData(id, temperature, powerConsumption, vibration);
    }
}
