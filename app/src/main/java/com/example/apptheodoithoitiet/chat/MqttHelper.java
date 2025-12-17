package com.example.apptheodoithoitiet.chat;

import android.util.Log;

import org.eclipse.paho.client.mqttv3.IMqttToken;
import org.eclipse.paho.client.mqttv3.MqttCallback;
import org.eclipse.paho.client.mqttv3.MqttClient;
import org.eclipse.paho.client.mqttv3.MqttConnectOptions;
import org.eclipse.paho.client.mqttv3.MqttException;
import org.eclipse.paho.client.mqttv3.MqttMessage;

public class MqttHelper {
    private static final String TAG = "MqttHelper";

    private MqttClient mqttClient;
    private String serverUri;
    private String clientId;
    private String username;
    private String password;

    public MqttHelper(String serverUri, String clientId, String username, String password) {
        this.serverUri = serverUri;
        this.clientId = clientId;
        this.username = username;
        this.password = password;
    }

    public void connect(MqttCallback callback) {
        new Thread(() -> {
            try {
                mqttClient = new MqttClient(serverUri, clientId, null);

                MqttConnectOptions options = new MqttConnectOptions();
                options.setAutomaticReconnect(true);
                options.setCleanSession(true);
                if (username != null && !username.isEmpty()) {
                    options.setUserName(username);
                    options.setPassword(password.toCharArray());
                }

                mqttClient.setCallback(callback);
                IMqttToken token = mqttClient.connectWithResult(options);
                //Log.d(TAG, "Connected to MQTT broker: " + token.getResponse().getServerURI());

            } catch (MqttException e) {
                Log.e(TAG, "Error connecting", e);
            }
        }).start();
    }

    public void subscribe(String topic) {
        new Thread(() -> {
            try {
                if (mqttClient != null && mqttClient.isConnected()) {
                    mqttClient.subscribe(topic, 1);
                    Log.d(TAG, "Subscribed to " + topic);
                }
            } catch (MqttException e) {
                Log.e(TAG, "Error subscribing", e);
            }
        }).start();
    }

    public void publish(String topic, String msg) {
        new Thread(() -> {
            try {
                if (mqttClient != null && mqttClient.isConnected()) {
                    MqttMessage message = new MqttMessage(msg.getBytes());
                    message.setQos(1);
                    mqttClient.publish(topic, message);
                    Log.d(TAG, "Published: " + msg);
                }
            } catch (MqttException e) {
                Log.e(TAG, "Error publishing", e);
            }
        }).start();
    }
}
