package br.com.vitorsalb.websocketapp.chat;

import lombok.*;

@Getter @Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder // Implementa o padrão Builder para facilitar a criação de instâncias.
public class ChatMessage {

    private String content;
    private String sender;
    private MessageType type;

}
