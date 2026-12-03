package es.jllopezalvarez.psp.ut02hilos.ejercicios.ejercicio16;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.Random;
import java.util.concurrent.atomic.AtomicInteger;

public class Paquete {
    private final int numPaquete;
    private final Prioridad prioridad;
    private final double peso;
    private final LocalDateTime llegada;

    // private static int numUltimoPaquete = 0;
    private static AtomicInteger numUltimoPaquete = new AtomicInteger(0);

    private static final Random random = new Random();

    public Paquete(int numPaquete, Prioridad prioridad, double peso, LocalDateTime llegada) {
        this.numPaquete = numPaquete;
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
        return new Paquete(numUltimoPaquete.incrementAndGet(), prioridad, peso, LocalDateTime.now());
    }
}
