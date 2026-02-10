import javax.swing.*;
import java.awt.*;

public class BatailleNavale extends JFrame {

    private JButton[][] grilleJ1 = new JButton[5][5];
    private JButton[][] grilleJ2 = new JButton[5][5];

    private boolean[][] bateauxJ1 = new boolean[5][5];
    private boolean[][] bateauxJ2 = new boolean[5][5];

    private boolean[][] tirsJ1 = new boolean[5][5];
    private boolean[][] tirsJ2 = new boolean[5][5];

    private int nbBateaux;
    private int restantsJ1;
    private int restantsJ2;

    private int joueur = 1;
    private boolean placement = true;

    private JLabel info = new JLabel("Joueur 1 : place tes bateaux", SwingConstants.CENTER);

    public BatailleNavale() {
        setTitle("Bataille Navale - Joueur contre Joueur");
        setSize(720, 430);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        nbBateaux = demanderNbBateaux();
        restantsJ1 = nbBateaux;
        restantsJ2 = nbBateaux;

        add(info, BorderLayout.NORTH);

        JPanel panel = new JPanel(new GridLayout(1, 2, 20, 0));
        panel.add(creerGrille(grilleJ1, 1));
        panel.add(creerGrille(grilleJ2, 2));
        add(panel, BorderLayout.CENTER);

        activerPlacementJ1();
    }

    private int demanderNbBateaux() {
        String s = JOptionPane.showInputDialog(this, "Nombre de bateaux (1 à 5) :");
        int n = Integer.parseInt(s);
        return Math.max(1, Math.min(5, n));
    }

    private JPanel creerGrille(JButton[][] grille, int numJoueur) {
        JPanel panel = new JPanel(new GridLayout(5, 5));
        panel.setBorder(BorderFactory.createTitledBorder("Joueur " + numJoueur));

        for (int i = 0; i < 5; i++) {
            for (int j = 0; j < 5; j++) {
                JButton btn = new JButton("~");
                grille[i][j] = btn;
                panel.add(btn);

                int x = i, y = j;
                btn.addActionListener(e -> clicCase(numJoueur, x, y));
            }
        }
        return panel;
    }

    private void clicCase(int numJoueur, int x, int y) {

        // ================= PLACEMENT =================
        if (placement) {

            if (joueur == 1 && numJoueur == 1 && !bateauxJ1[x][y] && restantsJ1 > 0) {
                bateauxJ1[x][y] = true;
                grilleJ1[x][y].setBackground(Color.GRAY);
                grilleJ1[x][y].setEnabled(false); // empêche double placement
                restantsJ1--;

                if (restantsJ1 == 0) {
                    joueur = 2;
                    info.setText("Joueur 2 : place tes bateaux");
                    JOptionPane.showMessageDialog(this, "Passe l'ordi au joueur 2");
                    activerPlacementJ2();
                }
            }

            if (joueur == 2 && numJoueur == 2 && !bateauxJ2[x][y] && restantsJ2 > 0) {
                bateauxJ2[x][y] = true;
                grilleJ2[x][y].setBackground(Color.GRAY);
                grilleJ2[x][y].setEnabled(false); // empêche double placement
                restantsJ2--;

                if (restantsJ2 == 0) {
                    placement = false;
                    joueur = 1;
                    // Reset compteur pour attaque
                    restantsJ1 = nbBateaux;
                    restantsJ2 = nbBateaux;
                    masquerGrilles();
                    info.setText("Joueur 1 : attaque !");
                    JOptionPane.showMessageDialog(this, "Passe l'ordi au joueur 1");
                    activerAttaque();
                }
            }
            return;
        }

        // ================= ATTAQUE =================
        if (joueur == 1 && numJoueur == 2 && !tirsJ1[x][y]) {
            attaquer(grilleJ2, bateauxJ2, tirsJ1, x, y, 2);
        }

        if (joueur == 2 && numJoueur == 1 && !tirsJ2[x][y]) {
            attaquer(grilleJ1, bateauxJ1, tirsJ2, x, y, 1);
        }
    }

    private void attaquer(JButton[][] grille, boolean[][] bateaux, boolean[][] tirs, int x, int y, int cible) {

        tirs[x][y] = true;          
        grille[x][y].setEnabled(false);

        // ===== TOUCHÉ =====
        if (bateaux[x][y]) {
            grille[x][y].setText("X");
            grille[x][y].setBackground(Color.RED);

            // 🔥 décrémente le compteur du joueur touché
            if (cible == 1) restantsJ1--;  // J2 attaque → touche J1
            else restantsJ2--;             // J1 attaque → touche J2

            // Vérification victoire immédiate
            if (restantsJ1 == 0) {
                info.setText("Victoire Joueur 2 !");
                JOptionPane.showMessageDialog(this, "Joueur 2 a gagné 🎉");
                désactiverToutesGrilles();
                return;
            }
            if (restantsJ2 == 0) {
                info.setText("Victoire Joueur 1 !");
                JOptionPane.showMessageDialog(this, "Joueur 1 a gagné 🎉");
                désactiverToutesGrilles();
                return;
            }

            // Touché = le joueur rejoue
            info.setText("Touché ! Joueur " + joueur + " rejoue !");
            activerAttaque();
            return;
        }

        // ===== RATÉ =====
        grille[x][y].setText("O");
        grille[x][y].setBackground(Color.CYAN);

        // Changement de joueur
        joueur = (joueur == 1) ? 2 : 1;
        masquerGrilles();
        JOptionPane.showMessageDialog(this, "Raté ! Passe l'ordi au joueur " + joueur);
        info.setText("Joueur " + joueur + " : attaque !");
        activerAttaque();
    }

    private void masquerGrilles() {
        for (int i = 0; i < 5; i++) {
            for (int j = 0; j < 5; j++) {
                if (!tirsJ1[i][j] && !bateauxJ1[i][j]) grilleJ1[i][j].setBackground(null);
                if (!tirsJ2[i][j] && !bateauxJ2[i][j]) grilleJ2[i][j].setBackground(null);
            }
        }
    }

    private void activerPlacementJ1() {
        setGrille(grilleJ1, true);
        setGrille(grilleJ2, false);
    }

    private void activerPlacementJ2() {
        setGrille(grilleJ1, false);
        setGrille(grilleJ2, true);
    }

    private void activerAttaque() {
        if (joueur == 1) {
            activerCasesAttaquables(grilleJ2, tirsJ1);
            setGrille(grilleJ1, false);
        } else {
            activerCasesAttaquables(grilleJ1, tirsJ2);
            setGrille(grilleJ2, false);
        }
    }

    private void activerCasesAttaquables(JButton[][] grille, boolean[][] tirs) {
        for (int i = 0; i < 5; i++) {
            for (int j = 0; j < 5; j++) {
                if (!tirs[i][j]) {
                    grille[i][j].setEnabled(true);
                }
            }
        }
    }

    private void setGrille(JButton[][] grille, boolean actif) {
        for (int i = 0; i < 5; i++) {
            for (int j = 0; j < 5; j++) {
                grille[i][j].setEnabled(actif);
            }
        }
    }

    private void désactiverToutesGrilles() {
        setGrille(grilleJ1, false);
        setGrille(grilleJ2, false);
    }

    public static void main(String[] args) {
        new BatailleNavale().setVisible(true);
    }
}
