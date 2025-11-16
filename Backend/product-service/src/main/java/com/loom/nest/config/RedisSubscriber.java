package com.loom.nest.config;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.stereotype.Component;

@Component
public class RedisSubscriber {

    @Autowired
    private SimpMessagingTemplate messagingTemplate;

    public void onMessage(String message, String channel) {

        // Broadcast to WebSocket clients
        messagingTemplate.convertAndSend("/topic/order-updates", message);
    }
}

