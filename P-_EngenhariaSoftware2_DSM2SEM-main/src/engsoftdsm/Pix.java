package engsoftdsm;
import javax.swing.JOptionPane;

public class Pix implements MetodoPagamento {
    @Override
    public boolean processar(double valor) {
        JOptionPane.showMessageDialog(null, "--- Gerando QR Code ---", "Pagamento Pix", JOptionPane.INFORMATION_MESSAGE);
        return true;
    }
}