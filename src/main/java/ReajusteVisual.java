
import javax.swing.JOptionPane;

public class ReajusteVisual {

    public static void main(String[] args) {

        Produto[] produtos = new Produto[5];

        produtos[0] = new Produto("f1", 25.0);
        produtos[1] = new Produto("F2", 10.0);
        produtos[2] = new Produto("f3", 8.5);
        produtos[3] = new Produto("f4", 6.0);
        produtos[4] = new Produto("f5", 15.0);

        String continuar = "S";

        while (continuar.equalsIgnoreCase("S")) {

            String menu = JOptionPane.showInputDialog(
                    "=== REAJUSTE DE PREÇOS ===\n"
                    + "1 - Reajustar um produto\n"
                    + "2 - Reajustar todos os produtos\n"
                    + "Escolha uma opção:"
            );

            if (menu == null) {
                break;
            }

            int opcao = Integer.parseInt(menu);

            switch (opcao) {

                case 1:

                    String nomeBusca = JOptionPane.showInputDialog(
                            "Digite o nome do produto:"
                    );

                    Produto produtoEncontrado = null;

                    for (int i = 0; i < produtos.length; i++) {

                        if (produtos[i].getNome().equalsIgnoreCase(nomeBusca)) {
                            produtoEncontrado = produtos[i];
                            break;
                        }
                    }

                    if (produtoEncontrado == null) {

                        JOptionPane.showMessageDialog(
                                null,
                                "Produto não encontrado!"
                        );

                    } else {

                        double precoAtual = produtoEncontrado.getPreco();

                        String percStr = JOptionPane.showInputDialog(
                                "Produto: " + produtoEncontrado.getNome()
                                + "\nPreço atual: R$ " + precoAtual
                                + "\nDigite o percentual de reajuste:"
                        );

                        double percentual = Double.parseDouble(percStr);

                        double novoPreco =
                                precoAtual * (1 + percentual / 100);

                        String confirmacao = JOptionPane.showInputDialog(
                                "Novo preço calculado: R$ " + novoPreco
                                + "\nConfirmar reajuste? (S/N)"
                        );

                        if (confirmacao.equalsIgnoreCase("S")) {

                            produtoEncontrado.setPreco(novoPreco);

                            JOptionPane.showMessageDialog(
                                    null,
                                    "Preço atualizado com sucesso!"
                                    + "\nNovo preço: R$ "
                                    + produtoEncontrado.getPreco()
                            );

                        } else {

                            JOptionPane.showMessageDialog(
                                    null,
                                    "Reajuste cancelado!"
                            );
                        }
                    }

                    break;

                case 2:

                    String percGeralStr = JOptionPane.showInputDialog(
                            "Digite o percentual de reajuste geral:"
                    );

                    double percentualGeral =
                            Double.parseDouble(percGeralStr);

                    String confirmacaoGeral =
                            JOptionPane.showInputDialog(
                                    "Deseja aplicar "
                                    + percentualGeral
                                    + "% em todos os produtos? (S/N)"
                            );

                    if (confirmacaoGeral.equalsIgnoreCase("S")) {

                        for (int i = 0; i < produtos.length; i++) {

                            double precoAtual = produtos[i].getPreco();

                            double novoPreco =
                                    precoAtual *
                                    (1 + percentualGeral / 100);

                            produtos[i].setPreco(novoPreco);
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

                    break;

                default:

                    JOptionPane.showMessageDialog(
                            null,
                            "Opção inválida!"
                    );
            }

            continuar = JOptionPane.showInputDialog(
                    "Deseja fazer novo reajuste? (S/N)"
            );

            if (continuar == null) {
                break;
            }
        }

        JOptionPane.showMessageDialog(
                null,
                "Programa encerrado!"
        );
    }
}
