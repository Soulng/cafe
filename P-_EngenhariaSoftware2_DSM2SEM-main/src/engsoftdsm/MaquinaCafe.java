package engsoftdsm;
import java.util.ArrayList;
import java.util.List;
import javax.swing.JOptionPane;

public class MaquinaCafe {
    private final List<Sabor> sabores = new ArrayList<>();

    public MaquinaCafe() {
        sabores.add(new Sabor("Expresso", 10, 3.50));
        sabores.add(new Sabor("Capuccino", 5, 5.00));
        sabores.add(new Sabor("Macchiato", 2, 6.50)); 
        sabores.add(new Sabor("Mocha", 1, 7.00));      
        sabores.add(new Sabor("Latte", 0, 6.00));      
        sabores.add(new Sabor("Chocolate", 8, 4.50));
    }

    public void realizarVenda(int indiceSabor, MetodoPagamento pagamento, double saldoUsuario) {
        Sabor selecionado = sabores.get(indiceSabor);

        if (selecionado.getDoses() == 0) {
            JOptionPane.showMessageDialog(null, "[LUZ VERMELHA] Operação cancelada: O sabor " + selecionado.getNome() + " esgotou.", "Erro de Estoque", JOptionPane.ERROR_MESSAGE);
            return; 
        }

        if (saldoUsuario < selecionado.getPreco()) {
            JOptionPane.showMessageDialog(null, "AVISO: Saldo insuficiente.\nO " + selecionado.getNome() + " custa R$ " + selecionado.getPreco(), "Saldo Insuficiente", JOptionPane.WARNING_MESSAGE);
            return; 
        }

        if (selecionado.getDoses() <= 2) {
            JOptionPane.showMessageDialog(null, "[LUZ AMARELA] Atenção: Poucas doses restantes de " + selecionado.getNome(), "Aviso de Estoque", JOptionPane.WARNING_MESSAGE);
        }

        JOptionPane.showMessageDialog(null, "Iniciando transação para: " + selecionado.getNome());
        
        if (pagamento.processar(selecionado.getPreco())) {
            JOptionPane.showMessageDialog(null, "Pagamento aprovado! Preparando café...\nCafé entregue com sucesso.", "Sucesso", JOptionPane.INFORMATION_MESSAGE);
            selecionado.usarDose();
        } else {
            JOptionPane.showMessageDialog(null, "ERRO: Falha na comunicação com o banco.", "Erro de Pagamento", JOptionPane.ERROR_MESSAGE);
        }
    }

    public List<Sabor> getListaSabores() {
        return this.sabores;
    }
}