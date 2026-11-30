package es.jllopezalvarez.psp.ut02hilos.ejercicios.ejercicio15;

import java.util.Optional;

public class Consumidor extends Thread {
    private final Cinta cinta;

    public Consumidor(String name, Cinta cinta) {
        super(name);
        this.cinta = cinta;
    }

    @Override
    public void run() {
        try {
            // Tiene que parar cuando pase CUALQUIERA de estas cosas
            // - Que le interrumpan
            // - Si no quedan sacos Y la cinta está parada
            while(!this.isInterrupted() && !(cinta.parada() && cinta.vacia()) ) {
                Optional<Saco> saco = cinta.quitarSaco(this.getName());
                if (saco.isEmpty()){
                    System.out.printf("El consumidor %s ha obtenido un optional vacío porque ya no había más sacos.%n", this.getName());
                }
                Thread.sleep(500);
            }
            System.out.printf("El consumidor %s finaliza porque ha sido interrumpido (con flag).%n", this.getName());
        } catch (InterruptedException e) {
            System.out.printf("El consumidor %s finaliza porque ha sido interrumpido (con interrupción).%n", this.getName());
        }

    }
}
