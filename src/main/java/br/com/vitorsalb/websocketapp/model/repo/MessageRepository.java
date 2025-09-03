package br.com.vitorsalb.websocketapp.model.repo;

import br.com.vitorsalb.websocketapp.model.entity.ChatMessage;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.UUID;

@Repository
public interface MessageRepository extends JpaRepository<ChatMessage, UUID> {
}
