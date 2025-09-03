package br.com.vitorsalb.websocketapp.model.service;

import br.com.vitorsalb.websocketapp.model.entity.ChatMessage;
import br.com.vitorsalb.websocketapp.model.repo.MessageRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
public class MessageService {

    @Autowired
    private MessageRepository messageRepository;

    public ChatMessage saveMessage(ChatMessage chatMessage) {
        chatMessage.setDataTime(LocalDateTime.now());
        return messageRepository.save(chatMessage);
    }
}
