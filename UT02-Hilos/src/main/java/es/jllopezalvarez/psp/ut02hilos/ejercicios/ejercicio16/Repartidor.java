package es.jllopezalvarez.psp.ut02hilos.ejercicios.ejercicio16;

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
            while(!this.isInterrupted()){
                
                Paquete paquete =  zonaCarga.recogerPaquete(this.getName());
                // Simulamos que se procesa el paquete, y si nos interrumpen antes
                // de terminar, lo devolvemos a la zona de carga

                try {
                    Thread.sleep(10_000); // Este tiempo podría calcularse en función de la distancia de reparto
                } catch (InterruptedException e){
                    // Podría haber interbloqueos si no hay espacio para dejar el paquete.
                    // ¿Zona de buffer?
                    zonaCarga.dejarPaquete(paquete, this.getName());
                }




                System.out.printf("%s ha repartido y descansa.%n", this.getName());
                Thread.sleep(random.nextLong(250, 1000));
            }
            System.out.printf("El repartidor %s ha sido interrumpido por flag.%n", this.getName());
        } catch (InterruptedException e) {
            System.out.printf("El repartidor %s ha sido interrumpido por interrupción.%n", this.getName());
        }
    }
}
