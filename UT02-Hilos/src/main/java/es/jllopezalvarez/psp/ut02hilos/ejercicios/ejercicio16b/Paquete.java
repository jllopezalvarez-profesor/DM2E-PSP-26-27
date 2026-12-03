package es.jllopezalvarez.psp.ut02hilos.ejercicios.ejercicio16b;

import java.time.LocalDateTime;
import java.util.Random;

public class Paquete {
    private final Prioridad prioridad;
    private final double peso;
    private final LocalDateTime llegada;

    private static final Random random = new Random();

    public Paquete(Prioridad prioridad, double peso, LocalDateTime llegada) {
        this.prioridad = prioridad;
        this.peso = peso;
        this.llegada = llegada;
    }

    public Prioridad getPrioridad() {
        return prioridad;
    }

    public double getPeso() {
        return peso;
    }

    public LocalDateTime getLlegada() {
        return llegada;
    }

    public static Paquete crearAleatorio() {
        Prioridad prioridad = Prioridad.values()[random.nextInt(Prioridad.values().length)];
        double peso = random.nextDouble(0.1, 10);
        return new Paquete(prioridad, peso, LocalDateTime.now());
    }
}
