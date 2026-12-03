package es.jllopezalvarez.psp.ut02hilos.ejercicios.ejercicio16;

import java.time.LocalDateTime;
import java.util.Comparator;
import java.util.Objects;

public class PaqueteComparator implements Comparator<Paquete> {
    @Override
    public int compare(Paquete p1, Paquete p2) {
        int result = 0;

        if (p1.getPrioridad() != p2.getPrioridad()) {
            if (p1.getPrioridad() == Prioridad.URGENTE)
                return 1;
            else
                return -1;
        }

        result = Double.compare(p1.getPeso(), p2.getPeso());


        if (result == 0 && !p1.equals(p2)) {
            result = p1.getLlegada().isBefore(p2.getLlegada()) ? 1 : -1;
        }


        return result;
    }
}
