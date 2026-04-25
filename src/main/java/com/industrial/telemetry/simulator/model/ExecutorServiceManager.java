package com.industrial.telemetry.simulator.model;

import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

public class ExecutorServiceManager {
    private final ScheduledExecutorService executor;
    private final MqttPublisher mqttPublisher;

    // construtor
    public ExecutorServiceManager(int poolSize) {
        this.executor = Executors.newScheduledThreadPool(poolSize);
        this.mqttPublisher = new MqttPublisher("tcp://broker.hivemq.com:1883");
    }

    public void start() {
        for(int i = 1; i <= 50; i++) {
			Machine machine = new Machine("M-" + i);

            executor.scheduleAtFixedRate(() -> {
                TelemetryData data = machine.generateTelemetry();

                System.out.println(
					data.getMachineId() + " | Temp: " + data.getTemperature() +
					" | Power: " + data.getPowerConsumption() +
					" | Vib: " + data.getVibration()
				);

                // Publicar os dados no MQTT
                try {
                    String payload = String.format("{\"machineId\":\"%s\", \"temperature\":%.2f, \"powerConsumption\":%.2f, \"vibration\":%.2f}",
                        data.getMachineId(), data.getTemperature(), data.getPowerConsumption(), data.getVibration());
                    mqttPublisher.publish("telemetry/topic", payload);
                } catch (Exception e) {
                    e.printStackTrace();
                }

            }, 0, 1, TimeUnit.SECONDS);
		}
    }

    public void shutdown() {
        System.out.println("Encerrando o executor...");
        executor.shutdown();
        try{
            mqttPublisher.disconnect();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
