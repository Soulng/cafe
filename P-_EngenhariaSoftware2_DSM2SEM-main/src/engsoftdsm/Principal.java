package engsoftdsm;

import javax.swing.JOptionPane;

public class Principal {

    public static void main(String[] args) {
        MaquinaCafe minhaMaquina = new MaquinaCafe();
        
        StringBuilder menu = new StringBuilder("--- Bem-vindo a cafeteria Guillermo&Gusttavo Cavalcante ---\n\n");
        
        for (int i = 0; i < minhaMaquina.getListaSabores().size(); i++) {
            Sabor s = minhaMaquina.getListaSabores().get(i);
            menu.append((i + 1)).append(". ").append(s.getNome())
                .append(" - R$ ").append(s.getPreco())
                .append("\nStatus: ").append(s.getStatusLuz()).append("\n\n");
        }
        
        try {
            String escolhaStr = JOptionPane.showInputDialog(null, menu.toString() + "Escolha seu sabor (1-6):");
            if (escolhaStr == null) return; // Caso o usuário clique em cancelar
            int escolha = Integer.parseInt(escolhaStr);
            
            String saldoStr = JOptionPane.showInputDialog("Digite seu saldo disponível:");
            if (saldoStr == null) return;
            double saldoDoCliente = Double.parseDouble(saldoStr);
            
            if (escolha < 1 || escolha > 6) {
                JOptionPane.showMessageDialog(null, "Opção inválida! Reinicie a máquina.");
            } else {
                String tipoPagStr = JOptionPane.showInputDialog("Escolha o método de pagamento:\n1 - Pix\n2 - Cartão");
                if (tipoPagStr == null) return;
                int tipoPagamento = Integer.parseInt(tipoPagStr);
                
                MetodoPagamento pagamento;
                if (tipoPagamento == 1) {
                    pagamento = new Pix();
                } else {
                    pagamento = new Cartao();
                }
                
                minhaMaquina.realizarVenda(escolha - 1, pagamento, saldoDoCliente);
            }
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(null, "Erro: Por favor, insira apenas números válidos.");
        }
    }
}