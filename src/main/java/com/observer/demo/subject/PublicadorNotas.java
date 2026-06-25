package com.observer.demo.subject;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Component;

import com.observer.demo.observer.EstudianteObserver;


@Component
public class PublicadorNotas {

    private List<EstudianteObserver> observadores = new ArrayList<>();

    public void agregarObservador(EstudianteObserver observador) {
        observadores.add(observador);
        System.out.println("[SISTEMA] Observador registrado: " + observador.getClass().getSimpleName());
    }

    public void eliminarObservador(EstudianteObserver observador) {
        observadores.remove(observador);
    }

    public void publicarNota(String mensaje) {
        System.out.println("[SISTEMA] Publicando nota a " + observadores.size() + " estudiante(s)...");
        for (EstudianteObserver observador : observadores) {
            observador.actualizar(mensaje);
        }
        observadores.clear(); 
    }

    public int getTotalObservadores() {
        return observadores.size();
    }
}
