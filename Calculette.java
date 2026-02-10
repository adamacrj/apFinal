import javax.swing.*;

public class Calculette extends JFrame {

    private static final long serialVersionUID = 1L;
	private JTextField txtA;
    private JTextField txtB;
    private JLabel lblResultat;

    public Calculette() {
        setTitle("Calculatrice");
        setSize(350, 250);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(null);

        JLabel lblA = new JLabel("Nombre 1 :");
        lblA.setBounds(30, 30, 80, 20);
        add(lblA);

        txtA = new JTextField();
        txtA.setBounds(110, 30, 150, 25);
        add(txtA);

        JLabel lblB = new JLabel("Nombre 2 :");
        lblB.setBounds(30, 70, 80, 20);
        add(lblB);

        txtB = new JTextField();
        txtB.setBounds(110, 70, 150, 25);
        add(txtB);

        JButton btnPlus = new JButton("+");
        btnPlus.setBounds(30, 110, 60, 30);
        add(btnPlus);

        JButton btnMoins = new JButton("-");
        btnMoins.setBounds(100, 110, 60, 30);
        add(btnMoins);

        JButton btnMult = new JButton("×");
        btnMult.setBounds(170, 110, 60, 30);
        add(btnMult);

        JButton btnDiv = new JButton("÷");
        btnDiv.setBounds(240, 110, 60, 30);
        add(btnDiv);

        lblResultat = new JLabel("Résultat : ");
        lblResultat.setHorizontalAlignment(SwingConstants.CENTER);
        lblResultat.setBounds(30, 160, 270, 30);
        add(lblResultat);

        btnPlus.addActionListener(e -> calcul('+'));
        btnMoins.addActionListener(e -> calcul('-'));
        btnMult.addActionListener(e -> calcul('*'));
        btnDiv.addActionListener(e -> calcul('/'));
    }

    private void calcul(char op) {
        try {
            double a = Double.parseDouble(txtA.getText());
            double b = Double.parseDouble(txtB.getText());
            double res = 0;

            switch (op) {
                case '+': res = a + b; break;
                case '-': res = a - b; break;
                case '*': res = a * b; break;
                case '/':
                    if (b == 0) {
                        lblResultat.setText("Division par zéro impossible !");
                        return;
                    }
                    res = a / b;
                    break;
            }

            lblResultat.setText("Résultat : " + res);

        } catch (NumberFormatException e) {
            lblResultat.setText("Entre des nombres valides !");
        }
    }

    public static void main(String[] args) {
        new Calculette().setVisible(true);
    }
}
