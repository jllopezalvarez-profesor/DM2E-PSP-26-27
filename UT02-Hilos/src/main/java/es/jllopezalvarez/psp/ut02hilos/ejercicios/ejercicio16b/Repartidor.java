package es.jllopezalvarez.psp.ut02hilos.ejercicios.ejercicio16b;

import java.util.Optional;
import java.util.Random;

public class Repartidor extends Thread{

    private final ZonaCarga zonaCarga;

    private static final Random random = new Random();

    public Repartidor(String name, ZonaCarga zonaCarga ){
        super(name);
        this.zonaCarga = zonaCarga;
    }
    
    @Override
    public void run() {
        try {
            while(!this.isInterrupted() && zonaCarga.getQuedaReparto()){
                
                Optional<Paquete> paquete =  zonaCarga.recogerPaquete(this.getName());
                if (paquete.isPresent()){
                    System.out.printf("%s ha repartido y descansa.%n", this.getName());
                    Thread.sleep(random.nextLong(250, 1000));
                }
            }
            if (zonaCarga.getQuedaReparto())
                System.out.printf("El repartidor %s ha sido interrumpido por flag.%n", this.getName());
            else
                System.out.printf("%s termina porque no hay más paquetes.%n", this.getName());

        } catch (InterruptedException e) {
            System.out.printf("El repartidor %s ha sido interrumpido por interrupción.%n", this.getName());
        }
    }
}
