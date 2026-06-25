package com.observer.demo.observer;


public class Estudiante implements EstudianteObserver {

    private String nombre;
    private String ultimaMensaje;

    public Estudiante(String nombre) {
        this.nombre = nombre;
    }

    @Override
    public void actualizar(String mensaje) {
        this.ultimaMensaje = mensaje;
        System.out.println("[NOTIFICACIÓN] " + nombre + " recibió: " + mensaje);
    }

    public String getNombre() {
        return nombre;
    }

    public String getUltimaMensaje() {
        return ultimaMensaje;
    }
}
