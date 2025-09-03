package br.com.vitorsalb.websocketapp.model.entity;

import br.com.vitorsalb.websocketapp.model.entity.enums.MessageType;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.*;

import java.time.LocalDateTime;
import java.util.UUID;

@Entity
@Getter @Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder // Implementa o padrão Builder para facilitar a criação de instâncias.
public class ChatMessage {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;
    private String content;
    private String sender;
    private MessageType type;
    private LocalDateTime dataTime;

}
