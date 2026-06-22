package com.example.mural.controllers;
import com.example.mural.repositories.Message;
import com.example.mural.repositories.MessageRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController // Define que este controlador responderá a chamadas da REST API
public class MensagemRestController {

    private final MessageRepository messageRepository;

    public MensagemRestController(MessageRepository messageRepository) {
        this.messageRepository = messageRepository;
    }

    @GetMapping(path = "/mensagens")
    public ResponseEntity<List<Message>> lista() {
        List<Message> lista = messageRepository.getMessages();

        // Retorna status 404 caso a lista esteja vazia, ou 200 (OK) com a lista em JSON
        if (lista.isEmpty()) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(lista);
    }

    @PostMapping(path = "/mensagens")
    public ResponseEntity<Message> cria(@RequestBody Message message) {
        try {
            messageRepository.save(message);
            return ResponseEntity.ok(message);
        } catch (Exception e) {
            return ResponseEntity.badRequest().build();
        }
    }
}
