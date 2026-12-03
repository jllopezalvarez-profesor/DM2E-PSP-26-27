package es.jllopezalvarez.psp.ut02hilos.ejercicios.ejercicio16b;

import java.util.Random;

public class Recepcionista extends Thread {

    private final ZonaCarga zonaCarga;

    private static final Random random = new Random();

    public Recepcionista(String name, ZonaCarga zonaCarga ){
        super(name);
        this.zonaCarga = zonaCarga;
    }

    @Override
    public void run() {
        try {
            while(!this.isInterrupted()){
                Paquete paquete = Paquete.crearAleatorio();
                zonaCarga.dejarPaquete(paquete, this.getName());
                System.out.printf("%s ha colocado y descansa.%n", this.getName());
                Thread.sleep(random.nextLong(250, 1000));
            }
            System.out.printf("El recepcionista %s ha sido interrumpido por flag.%n", this.getName());
        } catch (InterruptedException e) {
            System.out.printf("El recepcionista %s ha sido interrumpido por interrupción.%n", this.getName());
        }

    }
}
