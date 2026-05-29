
import javax.swing.*;

public class EstoqueComercial {

    /**
     * Ponto de entrada do sistema de estoque comercial. Inicializa o vetor de
     * produtos e exibe o menu principal para o usuário.
     *
     * @param args
     */
    public static void main(String[] args) {
        Produto[] estoque = new Produto[50];

        estoque[0] = new Produto("Arroz", 5.99, "kg", 100);
        estoque[1] = new Produto("Feijão", 8.49, "kg", 80);
        estoque[2] = new Produto("Óleo de Soja", 7.29, "litro", 60);
        estoque[3] = new Produto("Açúcar", 4.79, "kg", 90);
        estoque[4] = new Produto("Farinha de Trigo", 3.99, "kg", 70);
        estoque[5] = new Produto("Macarrão", 2.89, "pacote", 120);
        estoque[6] = new Produto("Sal", 1.99, "kg", 150);
        estoque[7] = new Produto("Café", 14.99, "pacote", 50);
        estoque[8] = new Produto("Leite", 4.49, "litro", 200);
        estoque[9] = new Produto("Manteiga", 9.99, "unidade", 40);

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
                case 1 ->
                    CadastroProdutoVisual.exibir(estoque);
                case 2 ->
                    MovimentacaoVisual.exibir(estoque);
                case 3 ->
                    ReajusteVisual.exibir(estoque);
                case 4 ->
                    RelatorioVisual.exibir(estoque);
                case 0 ->
                    JOptionPane.showMessageDialog(null, "Sistema finalizado.");
                default ->
                    JOptionPane.showMessageDialog(null, "Opção inválida!");
            }

        } while (opcao != 0);
    }
}
