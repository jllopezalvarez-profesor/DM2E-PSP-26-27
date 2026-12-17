package es.jllopezalvarez.psp.ut02hilos.ejercicios.examenra2;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Predicate;

public class Main {
    private static final int NUM_RECOLECTORES = 9;
    private static final int NUM_REPARTIDORES = 5;
    private static final long DURACION_JORNADA_MS = 5_000;

    public static void main(String[] args) throws InterruptedException {
        CamaraFrigorifica camaraFrigorifica = new CamaraFrigorifica();

        List<Recolector> recolectores = new ArrayList<>();
        for (int i = 1; i <= NUM_RECOLECTORES; i++) {
            Recolector recolector = new Recolector("Recolector " + i, camaraFrigorifica);
            recolector.start();
            recolectores.add(recolector);
        }

        List<Repartidor> repartidores = new ArrayList<>();
        for (int i = 1; i < NUM_REPARTIDORES ; i++) {
            Repartidor repartidor = new Repartidor("Repartidor "+ i, camaraFrigorifica);
            repartidor.start();
            repartidores.add(repartidor);
        }

        // Esperamos el tiempo establecido
        Thread.sleep(DURACION_JORNADA_MS);

        // Parar recolectores
        for (Recolector recolector : recolectores) {
            recolector.interrupt();
        }
        // Parar repartidores
        for (Repartidor repartidor : repartidores) {
            repartidor.interrupt();
        }

        // Esperar a los recolectores
        for (Recolector recolector : recolectores) {
            recolector.join();
        }
        // Esperar a los repartidores
        for (Repartidor repartidor : repartidores) {
            repartidor.join();
        }

        List<Caja> cajasRestantes = camaraFrigorifica.obtenerContenido();

        if (cajasRestantes.isEmpty()){
            System.out.println("No queda nada en la cámara frigorífica");
        } else {
            System.out.println("Contenido de la cámara frigorífica:");
            cajasRestantes.forEach(System.out::println);
            List<Fruta> tiposFrutaRestantes = cajasRestantes.stream().map(Caja::getFruta).distinct().toList();
            tiposFrutaRestantes.forEach(tipoFrutaActual ->{
                int totalTipo = cajasRestantes.stream()
                        //.filter(caja -> caja.getFruta() == tipoFrutaActual)
                        .filter(new Predicate<Caja>() {
                                    @Override
                                    public boolean test(Caja caja) {
                                        return caja.getFruta() == tipoFrutaActual;
                                    }
                                })
                        .mapToInt(Caja::getPeso)
                        .sum();
                System.out.printf("%s - %s%n", tipoFrutaActual, totalTipo);
            });
        }



    }

}
