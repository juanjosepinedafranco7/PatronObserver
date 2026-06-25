package com.observer.demo.dto;

import java.util.List;

public class PublicacionRequestDTO {

    private String mensaje;
    private List<String> estudiantes;

    public PublicacionRequestDTO() {
    }

    public PublicacionRequestDTO(String mensaje, List<String> estudiantes) {
        this.mensaje = mensaje;
        this.estudiantes = estudiantes;
    }

    public String getMensaje() {
        return mensaje;
    }

    public void setMensaje(String mensaje) {
        this.mensaje = mensaje;
    }

    public List<String> getEstudiantes() {
        return estudiantes;
    }

    public void setEstudiantes(List<String> estudiantes) {
        this.estudiantes = estudiantes;
    }
}
