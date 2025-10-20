package projet;
public class Marchandise {
    private int numero;
    private double poids;
    private double volume;

    public Marchandise(int numero, double poids, double volume) {
        this.numero = numero;
        this.poids = poids;
        this.volume = volume;
    }

    public int getNumero() {
        return numero;
    }

    public double getPoids() {
        return poids;
    }

    public double getVolume() {
        return volume;
    }

    
    public String toString() {
        return "Marchandise{" +
                "numero=" + numero +
                ", poids=" + poids +
                ", volume=" + volume +
                '}';
    }
}

