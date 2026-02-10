import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class DevineLeNombre extends JFrame {

    private JTextField textField;
    private JLabel labelResultat;
    private int nombreSecret;

    public DevineLeNombre() {
        setTitle("Devine le nombre");
        setSize(350, 200);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(null);

        nombreSecret = (int)(Math.random() * 100) + 1;

        JLabel lblTitre = new JLabel("Devine un nombre entre 1 et 100");
        lblTitre.setBounds(60, 10, 250, 20);
        add(lblTitre);

        textField = new JTextField();
        textField.setBounds(100, 40, 120, 25);
        add(textField);

        JButton btnTester = new JButton("Tester");
        btnTester.setBounds(120, 75, 80, 25);
        add(btnTester);

        labelResultat = new JLabel("");
        labelResultat.setHorizontalAlignment(SwingConstants.CENTER);
        labelResultat.setBounds(50, 115, 250, 25);
        add(labelResultat);

        btnTester.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                try {
                    int proposition = Integer.parseInt(textField.getText());

                    if (proposition < nombreSecret) {
                        labelResultat.setText("Trop petit !");
                    } 
                    else if (proposition > nombreSecret) {
                        labelResultat.setText("Trop grand !");
                    } 
                    else {
                        labelResultat.setText("Bravo ! 🎉 Nouveau nombre !");
                        nombreSecret = (int)(Math.random() * 100) + 1;
                    }

                } catch (NumberFormatException ex) {
                    labelResultat.setText("Entre un nombre valide !");
                }
            }
        });
    }

    public static void main(String[] args) {
        new DevineLeNombre().setVisible(true);
    }
}
