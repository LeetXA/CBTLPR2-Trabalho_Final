
//ADS471 - TRABALHO FINAL
//FERNANDA CRISTINA OLIVEIRA CB3038751
//LETÍCIA AMARAL XAVIER CB303920X


package br.edu.ifsp.academia;

import javax.swing.SwingUtilities;
import javax.swing.UIManager;

public class Main {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            try {
                UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
            } catch (Exception ignored) { }
            new TelaCadastro().setVisible(true);
        });
    }
}