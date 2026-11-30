package es.jllopezalvarez.psp.ut02hilos.ejercicios.ejercicio15;

import java.util.ArrayList;
import java.util.List;

public class Main {

    private static final int NUM_PRODUCTORES = 100;
    private static final int NUM_CONSUMIDORES = 80;
    private static final int TAM_CINTA = 15;
    private static final int PESO_MAX_CINTA = 300;
    private static final int MAX_SACOS_MISMO_TIPO = 7;
    private static final long TIEMPO_ESPERA_MAIN = 5_000;


    public static void main(String[] args) throws InterruptedException {
        // Crear cinta
        Cinta cinta = new Cinta(TAM_CINTA, MAX_SACOS_MISMO_TIPO, PESO_MAX_CINTA);

        // Crear productores
        List<Productor> productores = new ArrayList<>();
        for (int i = 1; i <= NUM_PRODUCTORES; i++) {
            Productor productor = new Productor("Productor " + i, cinta);
            productor.start();
            productores.add(productor);
        }

        // Crear consumidores
        List<Consumidor> consumidores = new ArrayList<>();
        for (int i = 1; i <= NUM_CONSUMIDORES; i++) {
            Consumidor consumidor = new Consumidor("Consumidor " + i, cinta);
            consumidor.start();
            consumidores.add(consumidor);
        }

        // Esperar un tiempo
        Thread.sleep(TIEMPO_ESPERA_MAIN);

        // Detener productores
        for (Productor productor : productores) {
            productor.interrupt();
            productor.join();
        }

        // Para cinta
        cinta.parar();

        // Ya no se detienen los consumidores, simplemente se espera
        for (Consumidor consumidor : consumidores) {
            consumidor.join();
        }

        System.out.println("El proceso ha terminado. En la cinta queda:");
        System.out.println(cinta.getSacos());


    }
}
