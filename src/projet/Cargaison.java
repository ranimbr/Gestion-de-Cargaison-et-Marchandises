package projet;
import java.util.ArrayList;
import java.util.List;

public abstract class Cargaison {
    protected double distance;
    protected List<Marchandise> marchandises;

    public Cargaison(double distance) {
        this.distance = distance;
        this.marchandises = new ArrayList<>();
    }

    public void ajouterMarchandise(Marchandise marchandise) {
        marchandises.add(marchandise);
    }

    public List<Marchandise> getMarchandises() {
        return marchandises;
    }

    public Marchandise consulterMarchandise(int numero) throws Exception {
        for (Marchandise m : marchandises) {
            if (m.getNumero() == numero) {
                return m;
            }
        }
        throw new Exception("Marchandise introuvable");
    }

    public double calculerVolumeTotal() {
        return marchandises.stream().mapToDouble(Marchandise::getVolume).sum();
    }

    public double calculerPoidsTotal() {
        return marchandises.stream().mapToDouble(Marchandise::getPoids).sum();
    }

    public abstract double calculerCout();

    @Override
    public String toString() {
        return "Cargaison{" +
                "distance=" + distance +
                ", marchandises=" + marchandises +
                '}';
    }
}
