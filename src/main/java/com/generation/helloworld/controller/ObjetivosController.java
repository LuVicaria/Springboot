package com.generation.helloworld.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import java.util.List;

@RestController
public class ObjetivosController {

    @GetMapping("/objetivos")
    public List<String> listarObjetivos() {
        return List.of(
            "Aprender fundamentos de Spring Boot",
            "Desenvolver APIs REST",
            "Praticar versionamento com Git/GitHub",
            "Consolidar conceitos de camadas (controller, service, repository)"
        );
    }
}
