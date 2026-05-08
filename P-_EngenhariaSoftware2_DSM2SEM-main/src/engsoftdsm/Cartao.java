package engsoftdsm;
import javax.swing.JOptionPane;

public class Cartao implements MetodoPagamento {
    @Override
    public boolean processar(double valor) {
        JOptionPane.showMessageDialog(null, "--- Processando Pagamento (Cartão) ---", "Pagamento Cartão", JOptionPane.INFORMATION_MESSAGE);
        return true; 
    }
}