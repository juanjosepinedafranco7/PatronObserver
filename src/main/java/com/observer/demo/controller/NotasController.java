package com.observer.demo.controller;

import java.util.Arrays;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.observer.demo.dto.PublicacionRequestDTO;
import com.observer.demo.dto.PublicacionResponseDTO;
import com.observer.demo.observer.Estudiante;
import com.observer.demo.subject.PublicadorNotas;


@RestController
@RequestMapping("/api/notas")
public class NotasController {

    @Autowired
    private PublicadorNotas publicador;

   
    @GetMapping("/publicar")
    public ResponseEntity<PublicacionResponseDTO> publicarNotaDefecto() {

        List<String> nombresEstudiantes = Arrays.asList("Juan", "María", "Carlos");

        for (String nombre : nombresEstudiantes) {
            publicador.agregarObservador(new Estudiante(nombre));
        }

        String mensaje = "Nueva calificación disponible en el sistema";
        publicador.publicarNota(mensaje);

        PublicacionResponseDTO response = new PublicacionResponseDTO(
                "Notificaciones enviadas correctamente",
                nombresEstudiantes.size(),
                nombresEstudiantes
        );

        return ResponseEntity.ok(response);
    }


    @PostMapping("/publicar")
    public ResponseEntity<PublicacionResponseDTO> publicarNotaPersonalizada(
            @RequestBody PublicacionRequestDTO request) {

        if (request.getMensaje() == null || request.getMensaje().isBlank()) {
            return ResponseEntity.badRequest().build();
        }

        if (request.getEstudiantes() == null || request.getEstudiantes().isEmpty()) {
            return ResponseEntity.badRequest().build();
        }

        for (String nombre : request.getEstudiantes()) {
            publicador.agregarObservador(new Estudiante(nombre));
        }

        publicador.publicarNota(request.getMensaje());

        PublicacionResponseDTO response = new PublicacionResponseDTO(
                "Notificaciones enviadas correctamente",
                request.getEstudiantes().size(),
                request.getEstudiantes()
        );

        return ResponseEntity.ok(response);
    }
}
