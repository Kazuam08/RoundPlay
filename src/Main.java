import interfacegrafica.TelaPrincipal;

import javax.swing.SwingUtilities;
import javax.swing.UIManager;

public class Main {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            try {
                UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
            } catch (Exception e) {
                // Se o tema do sistema não estiver disponível, usa o tema padrão do Swing.
            }

            TelaPrincipal tela = new TelaPrincipal();
            tela.setVisible(true);
        });
    }
}
