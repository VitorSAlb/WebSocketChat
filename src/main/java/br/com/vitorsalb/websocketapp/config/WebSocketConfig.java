package br.com.vitorsalb.websocketapp.config;

import org.springframework.context.annotation.Configuration;
import org.springframework.messaging.simp.config.MessageBrokerRegistry;
import org.springframework.web.socket.config.annotation.EnableWebSocketMessageBroker;
import org.springframework.web.socket.config.annotation.StompEndpointRegistry;
import org.springframework.web.socket.config.annotation.WebSocketMessageBrokerConfigurer;

@Configuration
@EnableWebSocketMessageBroker
// Habilita o suporte a WebSocket com STOMP, STOMP é um protocolo de mensagens simples usado para comunicação assíncrona entre clientes e servidores.
public class WebSocketConfig implements WebSocketMessageBrokerConfigurer {

    @Override
    public void registerStompEndpoints(StompEndpointRegistry registry) { // Registra o endpoint STOMP que os clientes usarão para se conectar ao servidor WebSocket.
        registry.addEndpoint("/ws").withSockJS();
    }

    @Override
    public void configureMessageBroker(MessageBrokerRegistry registry) {
        registry.setApplicationDestinationPrefixes("/app"); // Define o prefixo para destinos de mensagens que serão roteadas para métodos anotados com @MessageMapping.
        registry.enableSimpleBroker("/topic"); // Habilita um broker de mensagens simples e define o prefixo para destinos de mensagens que serão roteadas para os clientes.
    }
}
