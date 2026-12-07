package pt.uma.tpsi;

import javax.swing.*;
import java.awt.GridLayout;

public class TemperatureWindow {

    public static void main(String[] args) {
        SwingUtilities.invokeLater(TemperatureWindow::criarJanela);
    }

    private static void criarJanela() {
        JFrame frame = new JFrame("Validador de temperatura");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        JPanel painel = new JPanel(new GridLayout(4, 1, 5, 5));
        painel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        JLabel lblTemperatura = new JLabel("Temperatura (°C)");
        JTextField txtTemperatura = new JTextField(10);
        JButton btnValidar = new JButton("Validar");
        JLabel lblResultado = new JLabel(" ");

        painel.add(lblTemperatura);
        painel.add(txtTemperatura);
        painel.add(btnValidar);
        painel.add(lblResultado);

        btnValidar.addActionListener(e -> {
            try {
                int temp = TemperatureValidator.parseTemperature(txtTemperatura.getText());
                lblResultado.setText("Temperatura válida: " + temp + " °C");
            } catch (NumberFormatException ex) {
                lblResultado.setText(" ");
                JOptionPane.showMessageDialog(frame,
                        "Introduza um número inteiro (sem casas decimais).",
                        "Valor inválido", JOptionPane.ERROR_MESSAGE);
            } catch (TemperatureOutOfRangeException ex) {
                lblResultado.setText(" ");
                JOptionPane.showMessageDialog(frame,
                        ex.getMessage(),
                        "Fora do intervalo", JOptionPane.ERROR_MESSAGE);
            }
        });

        frame.add(painel);
        frame.pack();
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }
}