import javax.swing.JOptionPane;

public class ReajusteVisual {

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
            JOptionPane.showMessageDialog(null,
                    "Preço atualizado com sucesso!"
                    + "\nNovo preço: R$ " + String.format("%.2f", produtoEncontrado.getPreco())
            );
        } else {
            JOptionPane.showMessageDialog(null, "Reajuste cancelado!");
        }
    }

    private static void reajustarTodos(Produto[] estoque) {

        String percGeralStr = JOptionPane.showInputDialog("Digite o percentual de reajuste geral:");

        if (percGeralStr == null) return;

        double percentualGeral = Double.parseDouble(percGeralStr);

        String confirmacao = JOptionPane.showInputDialog(
                "Deseja aplicar " + percentualGeral + "% em todos os produtos? (S/N)"
        );

        if (confirmacao != null && confirmacao.equalsIgnoreCase("S")) {

            for (int i = 0; i < estoque.length; i++) {
                if (estoque[i] != null) {
                    double novoPreco = estoque[i].getPreco() * (1 + percentualGeral / 100);
                    estoque[i].setPreco(novoPreco);
                }
            }

            JOptionPane.showMessageDialog(null, "Reajuste geral aplicado com sucesso!");

        } else {
            JOptionPane.showMessageDialog(null, "Reajuste geral cancelado!");
        }
    }

    private static Produto buscarProduto(Produto[] estoque, String nome) {

        for (int i = 0; i < estoque.length; i++) {
            if (estoque[i] != null && estoque[i].getNome().equalsIgnoreCase(nome)) {
                return estoque[i];
            }
        }

        return null;
    }
}