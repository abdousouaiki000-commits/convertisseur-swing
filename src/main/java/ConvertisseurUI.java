
import javax.swing.*;

public class ConvertisseurUI extends JFrame {

    JTextField txtValeur;
    JComboBox<String> comboFrom;
    JComboBox<String> comboTo;
    JLabel resultat;

    String categorie = "Température";

    public ConvertisseurUI() {

        setTitle("Convertisseur Dynamique");
        setSize(400, 300);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(null);

        // ===== MENU =====
        JMenuBar menuBar = new JMenuBar();
        JMenu menu = new JMenu("Catégories");

        JMenuItem temp = new JMenuItem("Température");
        JMenuItem poids = new JMenuItem("Poids");
        JMenuItem distance = new JMenuItem("Distance");

        menu.add(temp);
        menu.add(poids);
        menu.add(distance);

        menuBar.add(menu);
        setJMenuBar(menuBar);

        // ===== INPUT =====
        JLabel labelValeur = new JLabel("Valeur:");
        labelValeur.setBounds(50, 50, 100, 30);
        add(labelValeur);

        txtValeur = new JTextField();
        txtValeur.setBounds(150, 50, 150, 30);
        add(txtValeur);

        comboFrom = new JComboBox<>();
        comboFrom.setBounds(50, 100, 120, 30);
        add(comboFrom);

        comboTo = new JComboBox<>();
        comboTo.setBounds(200, 100, 120, 30);
        add(comboTo);

        JButton btnConvert = new JButton("Convertir");
        btnConvert.setBounds(100, 150, 150, 30);
        add(btnConvert);

        resultat = new JLabel("Résultat:");
        resultat.setBounds(50, 200, 300, 30);
        add(resultat);

        // ===== ACTION MENU =====
        temp.addActionListener(e -> {
            categorie = "Température";
            updateUnites();
        });

        poids.addActionListener(e -> {
            categorie = "Poids";
            updateUnites();
        });

        distance.addActionListener(e -> {
            categorie = "Distance";
            updateUnites();
        });

        // ===== BOUTON =====
        btnConvert.addActionListener(e -> convertir());

        // initialisation
        updateUnites();

        setVisible(true);
    }

    // ===== UPDATE UNITS =====
    public void updateUnites() {

        DefaultComboBoxModel<String> modelFrom = new DefaultComboBoxModel<>();
        DefaultComboBoxModel<String> modelTo = new DefaultComboBoxModel<>();

        if (categorie.equals("Température")) {
            modelFrom.addElement("Celsius");
            modelFrom.addElement("Fahrenheit");
            modelFrom.addElement("Kelvin");

            modelTo.addElement("Celsius");
            modelTo.addElement("Fahrenheit");
            modelTo.addElement("Kelvin");

        } else if (categorie.equals("Poids")) {
            modelFrom.addElement("Grammes");
            modelFrom.addElement("Kilogrammes");
            modelFrom.addElement("Livre");

            modelTo.addElement("Grammes");
            modelTo.addElement("Kilogrammes");
            modelTo.addElement("Livre");

        } else {
            modelFrom.addElement("Mètre");
            modelFrom.addElement("Kilomètre");
            modelFrom.addElement("Mile");

            modelTo.addElement("Mètre");
            modelTo.addElement("Kilomètre");
            modelTo.addElement("Mile");
        }

        comboFrom.setModel(modelFrom);
        comboTo.setModel(modelTo);
    }


    // ===== CONVERTIR =====
    public void convertir() {
        try {
            double val = Double.parseDouble(txtValeur.getText());
            String from = comboFrom.getSelectedItem().toString();
            String to = comboTo.getSelectedItem().toString();

            double res = 0;

            if (categorie.equals("Température")) {
                res = Convertisseur.temperature(val, from, to);
            } else if (categorie.equals("Poids")) {
                res = Convertisseur.poids(val, from, to);
            } else {
                res = Convertisseur.distance(val, from, to);
            }

            resultat.setText("Résultat: " + res);

        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Erreur de saisie !");
        }
    }
}