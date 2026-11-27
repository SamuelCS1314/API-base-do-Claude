package com.sacchelli.api;

import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

/**
 * Exemplo de webhook: a catraca envia um POST para /api/catraca
 * com o header X-Webhook-Token.
 */
@RestController
@RequestMapping("/api/catraca")
public class CatracaController {

    public record Evento(String usuarioId, String horario, String tipo) {}

    private final List<Evento> eventos = new CopyOnWriteArrayList<>();

    @Value("${catraca.token}")
    private String tokenEsperado;

    @PostMapping
    public ResponseEntity<Map<String, Object>> receber(
            @RequestHeader(value = "X-Webhook-Token", required = false) String token,
            @RequestBody Evento evento) {

        if (!tokenEsperado.equals(token)) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(Map.of("erro", "Não autorizado"));
        }
        if (evento.usuarioId() == null || evento.horario() == null) {
            return ResponseEntity.badRequest().body(Map.of("erro", "Payload inválido"));
        }

        eventos.add(evento);
        return ResponseEntity.ok(Map.of("ok", true));
    }

    @GetMapping
    public List<Evento> listar() {
        return eventos;
    }
}
