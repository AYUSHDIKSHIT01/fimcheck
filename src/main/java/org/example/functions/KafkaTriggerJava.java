package org.example.functions;

import com.microsoft.azure.functions.annotation.*;
import com.microsoft.azure.functions.*;

/**
 * Azure Functions with Kafka Trigger.
 */
public class KafkaTriggerJava {
    /**
     * This function consume KafkaEvents on the localhost. Change the topic, brokerList, and consumerGroup to fit your enviornment.
     * The function is trigged one for each KafkaEvent
     *
     * @param kafkaEventData
     * @param context
     */
    @FunctionName("KafkaTriggerJava")
    public void run(
            @KafkaTrigger(name = "kafkaTrigger",
                    topic = "topic",
                    brokerList = "BrokerList",
                    username = "$ConnectionString",
                    password = "%KafkaPassword%",
                    authenticationMode = BrokerAuthenticationMode.PLAIN,
                    protocol = BrokerProtocol.SASLSSL,
                    consumerGroup = "$Default") String kafkaEventData,
            final ExecutionContext context) {
        context.getLogger().info(kafkaEventData);
    }


    @FunctionName("")
    public void xxfxxxast(
            @KafkaTrigger(name = "kafkaTrigger",
                    topic = "topic",
                    brokerList = "BrokerList",
                    username = "$ConnectionString",
                    password = "%KafkaPassword%",
                    authenticationMode = BrokerAuthenticationMode.PLAIN,
                    protocol = BrokerProtocol.SASLSSL,
                    consumerGroup = "$Default") String kafkaEventData,
            final ExecutionContext context) {
        context.getLogger().info(kafkaEventData);
    }

    @FunctionName("")
    public void zzxfzxcast(
            @KafkaTrigger(name = "kafkaTrigger",
                    topic = "topic",
                    brokerList = "BrokerList",
                    username = "$ConnectionString",
                    password = "%KafkaPassword%",
                    authenticationMode = BrokerAuthenticationMode.PLAIN,
                    protocol = BrokerProtocol.SASLSSL,
                    consumerGroup = "$Default") String kafkaEventData,
            final ExecutionContext context) {
        context.getLogger().info(kafkaEventData);
    }


    @FunctionName("")
    public void fghfast(
            @KafkaTrigger(name = "kafkaTrigger",
                    topic = "topic",
                    brokerList = "BrokerList",
                    username = "$ConnectionString",
                    password = "%KafkaPassword%",
                    authenticationMode = BrokerAuthenticationMode.PLAIN,
                    protocol = BrokerProtocol.SASLSSL,
                    consumerGroup = "$Default") String kafkaEventData,
            final ExecutionContext context) {
        context.getLogger().info(kafkaEventData);
    }


    @FunctionName("")
    public void fafgst(
            @KafkaTrigger(name = "kafkaTrigger",
                    topic = "topic",
                    brokerList = "BrokerList",
                    username = "$ConnectionString",
                    password = "%KafkaPassword%",
                    authenticationMode = BrokerAuthenticationMode.PLAIN,
                    protocol = BrokerProtocol.SASLSSL,
                    consumerGroup = "$Default") String kafkaEventData,
            final ExecutionContext context) {
        context.getLogger().info(kafkaEventData);
    }


    @FunctionName("")
    public void qqqweqeqwefafgst(
            @KafkaTrigger(name = "kafkaTrigger",
                    topic = "topic",
                    brokerList = "BrokerList",
                    username = "$ConnectionString",
                    password = "%KafkaPassword%",
                    authenticationMode = BrokerAuthenticationMode.PLAIN,
                    protocol = BrokerProtocol.SASLSSL,
                    consumerGroup = "$Default") String kafkaEventData,
            final ExecutionContext context) {
        context.getLogger().info(kafkaEventData);
    }

    @FunctionName("")
    public void qqwqweqwefafgst(
            @KafkaTrigger(name = "kafkaTrigger",
                    topic = "topic",
                    brokerList = "BrokerList",
                    username = "$ConnectionString",
                    password = "%KafkaPassword%",
                    authenticationMode = BrokerAuthenticationMode.PLAIN,
                    protocol = BrokerProtocol.SASLSSL,
                    consumerGroup = "$Default") String kafkaEventData,
            final ExecutionContext context) {
        context.getLogger().info(kafkaEventData);
    }

}

