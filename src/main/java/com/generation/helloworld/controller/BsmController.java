package com.generation.helloworld.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import java.util.List;

@RestController
public class BsmController {

    @GetMapping("/bsm")
    public List<String> listarBsms() {
        return List.of(
            "Persistência",
            "Mentalidade de Crescimento",
            "Orientação ao Futuro",
            "Responsabilidade Pessoal",
            "Trabalho em Equipe",
            "Comunicação",
            "Proatividade",
            "Orientação ao Detalhe"
        );
    }
}
