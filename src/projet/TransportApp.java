package projet;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

// Classe principale de l'application
public class TransportApp extends JFrame {
    private JComboBox<String> typeCargaisonCombo;
    private JTextField distanceField;
    private JTextField numeroField, poidsField, volumeField;
    private JTable marchandisesTable;
    private DefaultTableModel tableModel;
    private JLabel coutLabel;

    private Cargaison cargaison;

    // Constructeur de l'application
    public TransportApp() {
        setTitle("Gestion de Cargaisons");
        setSize(800, 600);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        // Panel pour créer une cargaison
        JPanel cargaisonPanel = new JPanel(new GridLayout(3, 2, 10, 10));
        cargaisonPanel.setBorder(BorderFactory.createTitledBorder("Créer une Cargaison"));

        typeCargaisonCombo = new JComboBox<>(new String[]{"Routière", "Aérienne"});
        distanceField = new JTextField();

        JButton createCargaisonButton = new JButton("Créer Cargaison");
        createCargaisonButton.addActionListener(e -> creerCargaison());

        cargaisonPanel.add(new JLabel("Type de Cargaison :"));
        cargaisonPanel.add(typeCargaisonCombo);
        cargaisonPanel.add(new JLabel("Distance (km) :"));
        cargaisonPanel.add(distanceField);
        cargaisonPanel.add(createCargaisonButton);

        // Panel pour ajouter une marchandise
        JPanel marchandisePanel = new JPanel(new GridLayout(4, 2, 10, 10));
        marchandisePanel.setBorder(BorderFactory.createTitledBorder("Ajouter une Marchandise"));

        numeroField = new JTextField();
        poidsField = new JTextField();
        volumeField = new JTextField();

        JButton addMarchandiseButton = new JButton("Ajouter Marchandise");
        addMarchandiseButton.addActionListener(e -> ajouterMarchandise());

        marchandisePanel.add(new JLabel("Numéro :"));
        marchandisePanel.add(numeroField);
        marchandisePanel.add(new JLabel("Poids (kg) :"));
        marchandisePanel.add(poidsField);
        marchandisePanel.add(new JLabel("Volume (m³) :"));
        marchandisePanel.add(volumeField);
        marchandisePanel.add(addMarchandiseButton);

        // Tableau pour afficher les marchandises
        tableModel = new DefaultTableModel(new String[]{"Numéro", "Poids", "Volume"}, 0);
        marchandisesTable = new JTable(tableModel);

        JScrollPane tableScrollPane = new JScrollPane(marchandisesTable);
        tableScrollPane.setBorder(BorderFactory.createTitledBorder("Marchandises"));

        // Bouton et label pour afficher le coût
        JButton calculateCostButton = new JButton("Afficher le Coût");
        calculateCostButton.addActionListener(e -> afficherCout());

        coutLabel = new JLabel("Coût : 0.0");
        coutLabel.setFont(new Font("Arial", Font.BOLD, 14));

        JPanel costPanel = new JPanel(new BorderLayout());
        costPanel.add(calculateCostButton, BorderLayout.NORTH);
        costPanel.add(coutLabel, BorderLayout.CENTER);

        // Ajouter les panels à la fenêtre principale
        add(cargaisonPanel, BorderLayout.NORTH);
        add(marchandisePanel, BorderLayout.CENTER);
        add(tableScrollPane, BorderLayout.EAST);
        add(costPanel, BorderLayout.SOUTH);

        setVisible(true);
    }

    private void creerCargaison() {
        String type = (String) typeCargaisonCombo.getSelectedItem();
        String distanceText = distanceField.getText();

        // Vérification basique sans exceptions
        if (distanceText.isEmpty() || !isNumeric(distanceText)) {
            JOptionPane.showMessageDialog(this, "Veuillez entrer une distance valide.");
            return;
        }

        double distance = Double.parseDouble(distanceText);
        cargaison = type.equals("Routière") ? new CargaisonRoutiere(distance) : new CargaisonAerienne(distance);

        JOptionPane.showMessageDialog(this, "Cargaison créée avec succès !");
        tableModel.setRowCount(0); // Réinitialiser le tableau
    }

    private void ajouterMarchandise() {
        if (cargaison == null) {
            JOptionPane.showMessageDialog(this, "Veuillez d'abord créer une cargaison.");
            return;
        }

        String numeroText = numeroField.getText();
        String poidsText = poidsField.getText();
        String volumeText = volumeField.getText();

        // Vérification basique sans exceptions
        if (!isNumeric(numeroText) || !isNumeric(poidsText) || !isNumeric(volumeText)) {
            JOptionPane.showMessageDialog(this, "Veuillez entrer des valeurs valides pour numéro, poids et volume.");
            return;
        }

        int numero = Integer.parseInt(numeroText);
        double poids = Double.parseDouble(poidsText);
        double volume = Double.parseDouble(volumeText);

        Marchandise marchandise = new Marchandise(numero, poids, volume);
        cargaison.ajouterMarchandise(marchandise);
        tableModel.addRow(new Object[]{numero, poids, volume});

        // Réinitialiser les champs
        numeroField.setText("");
        poidsField.setText("");
        volumeField.setText("");
    }

    private void afficherCout() {
        if (cargaison == null) {
            JOptionPane.showMessageDialog(this, "Veuillez d'abord créer une cargaison.");
            return;
        }

        double cout = cargaison.calculerCout();
        coutLabel.setText("Coût : " + cout);
    }

    private boolean isNumeric(String str) {
        return str.matches("-?\\d+(\\.\\d+)?");
    }

    public static void main(String[] args) {
        new TransportApp();
    }
}

// Classes liées à la cargaison
class Marchandise {
    private int numero;
    private double poids;
    private double volume;

    public Marchandise(int numero, double poids, double volume) {
        this.numero = numero;
        this.poids = poids;
        this.volume = volume;
    }

    public double getPoids() {
        return poids;
    }

    public double getVolume() {
        return volume;
    }
}

abstract class Cargaison {
    protected double distance;

    public Cargaison(double distance) {
        this.distance = distance;
    }

    public abstract double calculerCout();

    public void ajouterMarchandise(Marchandise marchandise) {
        // Ajoutez votre logique pour ajouter la marchandise ici
    }
}

class CargaisonRoutiere extends Cargaison {
    public CargaisonRoutiere(double distance) {
        super(distance);
    }

    @Override
    public double calculerCout() {
        return distance * 1.5;
    }
}

class CargaisonAerienne extends Cargaison {
    public CargaisonAerienne(double distance) {
        super(distance);
    }

    @Override
    public double calculerCout() {
        return distance * 2.5;
    }
}
