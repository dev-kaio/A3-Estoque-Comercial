import javax.swing.JOptionPane;

/**
 * Classe responsável pela interface visual de reajuste de preços dos produtos.
 * <p>
 * Permite:
 * <ul>
 *     <li>Reajustar o preço de um único produto;</li>
 *     <li>Reajustar o preço de todos os produtos do estoque;</li>
 *     <li>Buscar produtos pelo nome.</li>
 * </ul>
 * A interação com o usuário é realizada utilizando caixas de diálogo
 * da biblioteca JOptionPane.
 */
public class ReajusteVisual {

    /**
     * Exibe o menu principal de reajuste de preços.
     * <p>
     * O usuário pode escolher entre reajustar um único produto
     * ou todos os produtos do estoque.
     *
     * @param estoque Vetor contendo os produtos cadastrados.
     */
    public static void exibir(Produto[] estoque) {

        String continuar = "S";

        while (continuar.equalsIgnoreCase("S")) {

            String menu = """
                    === REAJUSTE DE PREÇOS ===
                    1 - Reajustar um produto
                    2 - Reajustar todos os produtos
                    Digite a opção desejada:
                    """;

            String entrada = JOptionPane.showInputDialog(menu);

            if (entrada == null) break;

            int opcao = Integer.parseInt(entrada);

            switch (opcao) {
                case 1 -> reajustarUm(estoque);
                case 2 -> reajustarTodos(estoque);
                default -> JOptionPane.showMessageDialog(null, "Opção inválida!");
            }

            continuar = JOptionPane.showInputDialog("Deseja fazer novo reajuste? (S/N)");

            if (continuar == null) break;
        }

        JOptionPane.showMessageDialog(null, "Reajuste encerrado.");
    }

    /**
     * Realiza o reajuste de preço de um único produto.
     * <p>
     * O usuário informa o nome do produto, o percentual de reajuste
     * e confirma a alteração antes da atualização do preço.
     *
     * @param estoque Vetor contendo os produtos cadastrados.
     */
    private static void reajustarUm(Produto[] estoque) {

        String nomeBusca = JOptionPane.showInputDialog("Digite o nome do produto:");

        if (nomeBusca == null) return;

        Produto produtoEncontrado = buscarProduto(estoque, nomeBusca);

        if (produtoEncontrado == null) {
            JOptionPane.showMessageDialog(null, "Produto não encontrado!");
            return;
        }

        double precoAtual = produtoEncontrado.getPreco();

        String percStr = JOptionPane.showInputDialog(
                "Produto: " + produtoEncontrado.getNome()
                + "\nPreço atual: R$ " + precoAtual
                + "\nDigite o percentual de reajuste:"
        );

        if (percStr == null) return;

        double percentual = Double.parseDouble(percStr);
        double novoPreco = precoAtual * (1 + percentual / 100);

        String confirmacao = JOptionPane.showInputDialog(
                "Novo preço calculado: R$ " + String.format("%.2f", novoPreco)
                + "\nConfirmar reajuste? (S/N)"
        );

        if (confirmacao != null && confirmacao.equalsIgnoreCase("S")) {
            produtoEncontrado.setPreco(novoPreco);

            JOptionPane.showMessageDialog(
                    null,
                    "Preço atualizado com sucesso!"
                    + "\nNovo preço: R$ "
                    + String.format("%.2f", produtoEncontrado.getPreco())
            );

        } else {
            JOptionPane.showMessageDialog(null, "Reajuste cancelado!");
        }
    }

    /**
     * Aplica um reajuste percentual em todos os produtos do estoque.
     * <p>
     * O usuário informa o percentual desejado e confirma a operação
     * antes da atualização dos preços.
     *
     * @param estoque Vetor contendo os produtos cadastrados.
     */
    private static void reajustarTodos(Produto[] estoque) {

        String percGeralStr = JOptionPane.showInputDialog(
                "Digite o percentual de reajuste geral:"
        );

        if (percGeralStr == null) return;

        double percentualGeral = Double.parseDouble(percGeralStr);

        String confirmacao = JOptionPane.showInputDialog(
                "Deseja aplicar " + percentualGeral
                + "% em todos os produtos? (S/N)"
        );

        if (confirmacao != null && confirmacao.equalsIgnoreCase("S")) {

            for (int i = 0; i < estoque.length; i++) {

                if (estoque[i] != null) {

                    double novoPreco =
                            estoque[i].getPreco() * (1 + percentualGeral / 100);

                    estoque[i].setPreco(novoPreco);
                }
            }

            JOptionPane.showMessageDialog(
                    null,
                    "Reajuste geral aplicado com sucesso!"
            );

        } else {
            JOptionPane.showMessageDialog(
                    null,
                    "Reajuste geral cancelado!"
            );
        }
    }

    /**
     * Busca um produto no estoque pelo nome.
     * <p>
     * A busca é realizada ignorando diferenças entre letras
     * maiúsculas e minúsculas.
     *
     * @param estoque Vetor contendo os produtos cadastrados.
     * @param nome Nome do produto a ser buscado.
     * @return O objeto Produto encontrado ou null caso não exista.
     */
    private static Produto buscarProduto(Produto[] estoque, String nome) {

        for (int i = 0; i < estoque.length; i++) {

            if (estoque[i] != null
                    && estoque[i].getNome().equalsIgnoreCase(nome)) {

                return estoque[i];
            }
        }

        return null;
    }
}