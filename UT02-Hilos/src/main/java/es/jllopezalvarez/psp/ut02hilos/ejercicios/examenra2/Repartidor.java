package es.jllopezalvarez.psp.ut02hilos.ejercicios.examenra2;

import java.util.Random;

public class Repartidor extends Thread {
    private static final long MIN_TIEMPO_RECOGIDA = 250;
    private static final long MAX_TIEMPO_RECOGIDA = 500;
    private static final long MIN_TIEMPO_DESCANSO = 250;
    private static final long MAX_TIEMPO_DESCANSO = 500;
    private static final Random random = new Random();
    private  final CamaraFrigorifica camaraFrigorifica;

    public Repartidor(String nombre, CamaraFrigorifica camaraFrigorifica){
        super(nombre);
        this.camaraFrigorifica = camaraFrigorifica;
    }

    @Override
    public void run() {
        try {
            while(!this.isInterrupted()){
                System.out.printf("[%s] - Recojo una una caja de fruta para repartirla.%n", this.getName());
                Thread.sleep(random.nextLong(MIN_TIEMPO_RECOGIDA, MAX_TIEMPO_RECOGIDA));
                Caja caja = camaraFrigorifica.cogerCaja(this.getName());
                System.out.printf("[%s] - Descanso un poco.%n", this.getName());
                Thread.sleep(random.nextLong(MIN_TIEMPO_DESCANSO, MAX_TIEMPO_DESCANSO));
            }
            System.out.printf("[%s] - He sido interrumpido por flag.%n", this.getName());
        } catch (InterruptedException e) {
            System.out.printf("[%s] - He sido interrumpido por excepción.%n", this.getName());
        }

    }

}
