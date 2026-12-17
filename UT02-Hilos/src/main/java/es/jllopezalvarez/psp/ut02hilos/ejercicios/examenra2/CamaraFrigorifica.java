package es.jllopezalvarez.psp.ut02hilos.ejercicios.examenra2;

import java.util.Deque;
import java.util.LinkedList;
import java.util.List;

public class CamaraFrigorifica {
    private static final int ALTURA_MAXIMA_PILA = 8;
    private static final int PESO_MAXIMO_PILA = 150;

    private final Deque<Caja> pila = new LinkedList<>();

    public synchronized void ponerCaja(Caja caja, String nombreRecolector) throws InterruptedException {

        System.out.printf("El recolector %s intenta poner una caja de %s y %s kg.%n",
                nombreRecolector, caja.getFruta(), caja.getPeso());
        while((pila.size() >= ALTURA_MAXIMA_PILA) ||
                (pila.stream().mapToInt(Caja::getPeso).sum() + caja.getPeso() > PESO_MAXIMO_PILA)){
            System.out.printf("El recolector %s no puede poner la caja porque está llena la pila o porque sobrepasa el peso.%n", nombreRecolector);
            this.wait();
        }
        pila.push(caja);

        notifyAll();
    }

    public synchronized Caja cogerCaja(String nombreRepartidor) throws InterruptedException {
        System.out.printf("El repartidor %s intenta coger una caja.%n", nombreRepartidor);

        while(pila.isEmpty()){
            System.out.printf("El repartidor %s no puede coger una caja porque la pila está vacía.%n", nombreRepartidor);
            wait();
        }

        notifyAll();

        return pila.pop();
    }

    public synchronized List<Caja> obtenerContenido(){
        return List.copyOf(pila);
    }



}
