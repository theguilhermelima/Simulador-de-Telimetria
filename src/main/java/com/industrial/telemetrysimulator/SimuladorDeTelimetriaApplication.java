package com.industrial.telemetrysimulator;

import org.springframework.boot.autoconfigure.SpringBootApplication;

import com.industrial.telemetrysimulator.model.ExecutorServiceManager;
import com.industrial.telemetrysimulator.subscriber.MqttSubscriber;

@SpringBootApplication
public class SimuladorDeTelimetriaApplication {
	public static void main(String[] args) throws InterruptedException {

		// Iniciar o Subscribe
		MqttSubscriber subscriber = new MqttSubscriber("tcp://broker.hivemq.com:1883");
		subscriber.subscribe("telemetry/topic");

		ExecutorServiceManager manager = new ExecutorServiceManager(10);
		manager.start(); // Inicia a execucao

		// Para o executor apos 10 segundos
		Thread.sleep(100000);
		manager.shutdown();
	}

}
