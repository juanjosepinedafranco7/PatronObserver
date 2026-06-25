package com.observer.demo.dto;

import java.util.List;


public class PublicacionResponseDTO {

    private String mensaje;
    private int totalNotificados;
    private List<String> estudiantesNotificados;

    public PublicacionResponseDTO() {
    }

    public PublicacionResponseDTO(String mensaje, int totalNotificados, List<String> estudiantesNotificados) {
        this.mensaje = mensaje;
        this.totalNotificados = totalNotificados;
        this.estudiantesNotificados = estudiantesNotificados;
    }

    public String getMensaje() {
        return mensaje;
    }

    public void setMensaje(String mensaje) {
        this.mensaje = mensaje;
    }

    public int getTotalNotificados() {
        return totalNotificados;
    }

    public void setTotalNotificados(int totalNotificados) {
        this.totalNotificados = totalNotificados;
    }

    public List<String> getEstudiantesNotificados() {
        return estudiantesNotificados;
    }

    public void setEstudiantesNotificados(List<String> estudiantesNotificados) {
        this.estudiantesNotificados = estudiantesNotificados;
    }
}
