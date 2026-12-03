package es.jllopezalvarez.psp.ut02hilos.ejercicios.ejercicio16b;

import java.util.ArrayList;
import java.util.List;

public class Main {

    public static final int NUM_MAX_PAQUETES = 10;
    public static final int PESO_MAXIMO = 50;
    public static final int NUM_RECEPCIONISTAS = 5;
    public static final int NUM_REPARTIDORES = 5;

    public static void main(String[] args) throws InterruptedException {
        ZonaCarga zonaCarga = new ZonaCarga(NUM_MAX_PAQUETES, PESO_MAXIMO);

        List<Recepcionista> recepcionistas = new ArrayList<>();
        for (int i = 0; i < NUM_RECEPCIONISTAS; i++) {
            Recepcionista recepcionista = new Recepcionista("Recepcionista " + i, zonaCarga);
            recepcionista.start();
            recepcionistas.add(recepcionista);
        }

        List<Repartidor> repartidores = new ArrayList<>();
        for (int i = 0; i < NUM_REPARTIDORES; i++) {
            Repartidor repartidor = new Repartidor("Repartidor " + i, zonaCarga);
            repartidor.start();
            repartidores.add(repartidor);

        }

        Thread.sleep(20_000);

        for (Recepcionista recepcionista : recepcionistas) {
            recepcionista.interrupt();
            recepcionista.join();
        }

        zonaCarga.detenerReparto();

        System.out.println("Recepcionistas detenidos, esperamos que terminen repartidores.");



        for (Repartidor repartidor : repartidores) {
            //repartidor.interrupt();
            repartidor.join();
        }

        System.out.println("Programa finalizado");
    }
}
