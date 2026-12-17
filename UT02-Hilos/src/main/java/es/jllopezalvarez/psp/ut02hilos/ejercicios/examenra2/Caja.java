package es.jllopezalvarez.psp.ut02hilos.ejercicios.examenra2;

public class Caja {
    private final int peso;
    private final Fruta fruta;

    public Caja(int peso, Fruta fruta) {
        this.peso = peso;
        this.fruta = fruta;
    }

    public int getPeso() {
        return peso;
    }

    public Fruta getFruta() {
        return fruta;
    }


    @Override
    public String toString() {
        return "Caja{" +
                "peso=" + peso +
                ", fruta=" + fruta +
                '}';
    }
}
