package com.sacchelli.api;

import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicLong;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/usuarios")
public class UsuarioController {

    public record Usuario(Long id, String nome, String departamento) {}

    // Dados em memória, só para teste: somem quando a API reinicia.
    // Para persistir, troque por um banco de dados (ex.: PostgreSQL).
    private final List<Usuario> usuarios =
            new CopyOnWriteArrayList<>(List.of(new Usuario(1L, "Maria", "Financeiro")));
    private final AtomicLong seq = new AtomicLong(1);

    @GetMapping
    public List<Usuario> listar() {
        return usuarios;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Usuario criar(@RequestBody Usuario novo) {
        Usuario salvo = new Usuario(seq.incrementAndGet(), novo.nome(), novo.departamento());
        usuarios.add(salvo);
        return salvo;
    }
}
