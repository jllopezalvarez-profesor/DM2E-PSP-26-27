package es.jllopezalvarez.psp.ut02hilos.ejercicios.ejercicio16;

import java.util.PriorityQueue;

public class ZonaCarga {
    private final int numMaxPaquetes;
    private final double pesoMaximo;

    PriorityQueue<Paquete> zonaCarga = new PriorityQueue<>(new PaqueteComparator());

    public ZonaCarga(int numMaxPaquetes, double pesoMaximo) {
        this.numMaxPaquetes = numMaxPaquetes;
        this.pesoMaximo = pesoMaximo;
    }

    public synchronized void dejarPaquete(Paquete paquete, String recepcionista) throws InterruptedException {
        while(!paqueteValido(paquete)){
            System.out.printf("El recepcionista %s tiene que esperar porque no cabe el paquete (por cantidad o por peso).%n", recepcionista);
            this.wait();
        }

        this.zonaCarga.add(paquete);

        this.notifyAll();
    }


    public synchronized  Paquete recogerPaquete(String repartidor) throws InterruptedException {
        while(this.zonaCarga.isEmpty()){
            System.out.printf("El repartidor %s tiene que esperar porque no hay paquetes.%n", repartidor);
            this.wait();
        }

        Paquete paquete = this.zonaCarga.remove();

        this.notifyAll();

        return paquete;

    }

    private boolean paqueteValido(Paquete paquete) {
        if (this.zonaCarga.size() >= numMaxPaquetes)
            return false;

        double pesoActual = this.zonaCarga.stream().mapToDouble(Paquete::getPeso).sum();
//        System.out.printf("Peso actual: %s%n", pesoActual);
//        System.out.printf("Peso tras poner paquete: %s%n", pesoActual + paquete.getPeso());
        if ((pesoActual + paquete.getPeso() ) > this.pesoMaximo)
            return false;

        return true;
    }


}
