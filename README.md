# Industrial Telemetry Simulator 🏭

Este projeto é um simulador de telemetria industrial desenvolvido em Java para demonstrar a geração, transmissão e consumo de dados de sensores em tempo real. Ele simula o comportamento de múltiplas máquinas operando simultaneamente e enviando métricas para um broker MQTT.

## 🚀 Funcionalidades

- **Simulação de Máquinas:** Cada máquina possui comportamento próprio com geração de ruído estocástico para simular dados reais de temperatura, consumo de energia e vibração.
- **Arquitetura Multithreading:** Uso de `ScheduledExecutorService` para gerenciar a execução paralela de 50+ máquinas sem bloquear a aplicação principal.
- **Comunicação MQTT:** Implementação completa de Producer e Subscriber utilizando a biblioteca Eclipse Paho.
- **Dados Suavizados:** Algoritmo interno para evitar saltos irreais nos dados, mantendo a consistência física (clamping) e variações graduais.

## 🛠️ Tecnologias Utilizadas

- **Linguagem:** Java 17+
- **Framework:** Spring Boot (Base da aplicação)
- **Mensageria:** Protocolo MQTT (Broker Público HiveMQ)
- **Concorrência:** Java Util Concurrent (ThreadPools)
- **Dependências:** Eclipse Paho MQTT Client

## 🏗️ Arquitetura do Sistema


O sistema está dividido em três camadas principais:
1. **Model/Machine:** Representa o ativo físico e a lógica de geração de dados.
2. **Executor Manager:** O "orquestrador" que gerencia o ciclo de vida das threads e o agendamento das tarefas.
3. **MQTT Layer:** Responsável pela abstração da conexão e publicação/assinatura de tópicos.

## 📊 Estrutura dos Dados

Os dados são enviados no formato JSON para o tópico `telemetry/topic`:

```json
{
  "machineId": "M-1",
  "temperature": 72.45,
  "powerConsumption": 125.30,
  "vibration": 2.15
}
```

## 🏁 Como Executar

1.Pré-requisitos:
 - JDK 17 ou superior.
 - Maven instalado.

2.Clonar o repositório:

```
git clone [https://github.com/seu-usuario/industrial-telemetry-simulator.git](https://github.com/seu-usuario/industrial-telemetry-simulator.git)
```

3.Executar a aplicação:

```
mvn spring-boot:run
```

4.Observar o Console:
Você verá os logs de conexão do Subscriber e as publicações das 50 máquinas em tempo real.

## ⚙️ Configurações

No arquivo ```SimuladorDeTelimetriaApplication.java```, você pode ajustar:

- Pool Size: Quantidade de threads disponíveis para o processamento.
- Duração do Teste: O tempo que o simulador ficará ativo antes do shutdown automático.
- Quantidade de Máquinas: Alterável no loop dentro do ```ExecutorServiceManager```.

## Desenvolvido por Guilherme Lima
projeto iniciado em 23/04/2026.