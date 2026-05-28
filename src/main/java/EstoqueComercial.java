
import javax.swing.*;

public class EstoqueComercial {

    /**
     * Ponto de entrada do sistema de estoque comercial. Inicializa o vetor de produtos e exibe o menu principal para o usuário.
     * @param args
     */
    public static void main(String[] args) {
        Produto[] estoque = new Produto[50];
        exibirMenu(estoque);
    }

    /**
     * Exibe o menu principal do sistema e direciona para as funcionalidades
     * correspondentes.
     *
     * @param estoque
     */
    public static void exibirMenu(Produto[] estoque) {
        int opcao;

        do {
            String menu = """
                    ===== MENU PRINCIPAL =====
                    1 - Cadastrar Produto
                    2 - Movimentação
                    3 - Reajuste de Preços
                    4 - Relatórios
                    0 - Finalizar
                    
                    Digite a opção desejada:
                    """;

            opcao = Integer.parseInt(JOptionPane.showInputDialog(menu));

            switch (opcao) {
                case 1 -> CadastroProdutoVisual.exibir(estoque);
                case 2 -> MovimentacaoVisual.exibir(estoque);
                case 3 -> ReajusteVisual.exibir(estoque);
                case 4 -> RelatorioVisual.exibir(estoque);
                case 0 -> JOptionPane.showMessageDialog(null, "Sistema finalizado.");
                default -> JOptionPane.showMessageDialog(null, "Opção inválida!");
            }

        } while (opcao != 0);
    }
}
