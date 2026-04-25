package com.industrial.telemetry.simulator.model;

import org.eclipse.paho.client.mqttv3.*;

public class MqttPublisher {

    private MqttClient client;
    private final String brokerUrl;

    public MqttPublisher(String brokerUrl) {
        this.brokerUrl = brokerUrl;
        connect();
    }

    private synchronized void connect() {
    try {
        if (client != null && client.isConnected()) return;

        this.client = new MqttClient(brokerUrl, MqttClient.generateClientId());

        MqttConnectOptions options = new MqttConnectOptions();
        options.setAutomaticReconnect(true);
        options.setCleanSession(true);

        client.connect(options);
        System.out.println("✅ Conectado ao broker MQTT");

        } catch (MqttException e) {
            System.out.println("❌ Falha ao conectar no MQTT");
        }
    }

    public void publish(String topic, String payload) {
        try {
            if (client == null || !client.isConnected()) {
                // não tenta reconectar aqui
                return;
            }

            MqttMessage message = new MqttMessage(payload.getBytes());
            message.setQos(0);

            client.publish(topic, message);

        } catch (MqttException e) {
            System.out.println("❌ Erro ao publicar");
        }
    }

    public void disconnect() {
        try {
            if (client != null && client.isConnected()) {
                client.disconnect();
                System.out.println("🔌 Desconectado do MQTT");
            }
        } catch (MqttException e) {
            e.printStackTrace();
        }
    }
}