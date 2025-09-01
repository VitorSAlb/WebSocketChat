package br.com.vitorsalb.websocketapp.chat;

import org.springframework.messaging.handler.annotation.MessageMapping;
import org.springframework.messaging.handler.annotation.Payload;
import org.springframework.messaging.handler.annotation.SendTo;
import org.springframework.messaging.simp.SimpMessageHeaderAccessor;
import org.springframework.messaging.simp.broker.SimpleBrokerMessageHandler;
import org.springframework.stereotype.Controller;

@Controller
public class ChatController {

    @MessageMapping("/chat.sendMessage") // Mapeia mensagens enviadas para o endpoint /chat.sendMessage
    @SendTo("/topic/public") // Envia a resposta para o tópico /topic/public
    public ChatMessage sendMessage(@Payload ChatMessage chatMessage) { // O @Payload indica que o corpo da mensagem será mapeado para o objeto ChatMessage.
        return chatMessage;
    }

    @MessageMapping("/chat.addUser")
    @SendTo("/topic/public")
    public ChatMessage addUser(@Payload ChatMessage chatMessage, SimpMessageHeaderAccessor headerAccessor) {
        headerAccessor.getSessionAttributes().put("username", chatMessage.getSender()); // Adiciona o nome do usuário às atributos da sessão WebSocket.
        return chatMessage;
    }
}
