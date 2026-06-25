package com.observer.demo;

import static org.junit.jupiter.api.Assertions.assertEquals;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

import com.observer.demo.observer.Estudiante;
import com.observer.demo.subject.PublicadorNotas;

@SpringBootTest
class ObserverDemoApplicationTests {

    private PublicadorNotas publicador;

    @BeforeEach
    void setUp() {
        publicador = new PublicadorNotas();
    }

    @Test
    void contextLoads() {
    }

    @Test
    void testPublicadorRegistraObservadores() {
        Estudiante estudiante1 = new Estudiante("Juan");
        Estudiante estudiante2 = new Estudiante("María");

        publicador.agregarObservador(estudiante1);
        publicador.agregarObservador(estudiante2);

        assertEquals(2, publicador.getTotalObservadores());
    }

    @Test
    void testEstudianteRecibeNotificacion() {
        Estudiante estudiante = new Estudiante("Carlos");
        publicador.agregarObservador(estudiante);

        publicador.publicarNota("Nota disponible: 4.5");

        assertEquals("Nota disponible: 4.5", estudiante.getUltimaMensaje());
    }

    @Test
    void testMultiplesEstudiantesReciben() {
        Estudiante e1 = new Estudiante("Ana");
        Estudiante e2 = new Estudiante("Luis");
        Estudiante e3 = new Estudiante("Sofía");

        publicador.agregarObservador(e1);
        publicador.agregarObservador(e2);
        publicador.agregarObservador(e3);

        String mensaje = "Calificación final registrada";
        publicador.publicarNota(mensaje);

        assertEquals(mensaje, e1.getUltimaMensaje());
        assertEquals(mensaje, e2.getUltimaMensaje());
        assertEquals(mensaje, e3.getUltimaMensaje());
    }
}
