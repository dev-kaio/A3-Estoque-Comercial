import java.awt.Font;
import java.text.NumberFormat;
import java.util.Arrays;
import java.util.Comparator;
import java.util.Locale;
import javax.swing.JOptionPane;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;

/**
 * Classe responsável por gerar e exibir relatórios do estoque comercial, como lista de preços e balanço físico-financeiro, utilizando interfaces gráficas para melhor visualização.
 */
public class RelatorioVisual {

    /**
     * Exibe o menu de relatórios e direciona para as opções correspondentes.
     * @param estoque
     */
    public static void exibir(Produto[] estoque) {
        String opcao;

        do {
            opcao = JOptionPane.showInputDialog(
                    null,
                    "===== RELATÓRIOS =====\n\n"
                            + "1 - Lista de Preços\n"
                            + "2 - Balanço Físico-Financeiro\n"
                            + "0 - Retornar\n\n"
                            + "Escolha uma opção:",
                    "Menu de Relatórios",
                    JOptionPane.QUESTION_MESSAGE
            );

            if (opcao == null) return;

            switch (opcao.trim()) {
                case "1" -> listaDePrecos(estoque);
                case "2" -> balancoFisicoFinanceiro(estoque);
                case "0" -> JOptionPane.showMessageDialog(null,
                        "Retornando ao menu principal...",
                        "Relatórios",
                        JOptionPane.INFORMATION_MESSAGE);
                default  -> JOptionPane.showMessageDialog(null,
                        "Opção inválida. Tente novamente.",
                        "Erro",
                        JOptionPane.ERROR_MESSAGE);
            }

        } while (!opcao.trim().equals("0"));
    }

    /**
     * Conta quantos produtos estão cadastrados no estoque (não nulos).
     * subrotina auxiliar
     * @param estoque
     * @return quantidade de produtos cadastrados
     */
    private static int contarProdutos(Produto[] estoque) {
        int count = 0;
        for (int i = 0; i < estoque.length; i++) {
            if (estoque[i] != null) count++;
        }
        return count;
    }

    /**
     * Gera e exibe a lista de preços dos produtos cadastrados, ordenada por nome.
     * @param estoque
     */
    private static void listaDePrecos(Produto[] estoque) {
        if (contarProdutos(estoque) == 0) {
            JOptionPane.showMessageDialog(null,
                    "Nenhum produto cadastrado.",
                    "Lista de Preços",
                    JOptionPane.INFORMATION_MESSAGE);
            return;
        }

        Produto[] ordenados = copiarNaoNulos(estoque);
        ordenarPorNome(ordenados);

        NumberFormat moeda = NumberFormat.getCurrencyInstance(new Locale("pt", "BR"));

        StringBuilder relatorio = new StringBuilder();
        relatorio.append("LISTA DE PREÇOS\n");
        relatorio.append("------------------------------------------------------------\n");
        relatorio.append(String.format("%-25s %-15s %-15s%n", "Produto", "Unidade", "Preço"));
        relatorio.append("------------------------------------------------------------\n");

        for (int i = 0; i < ordenados.length; i++) {
            relatorio.append(String.format(
                    "%-25s %-15s %-15s%n",
                    ordenados[i].getNome(),
                    ordenados[i].getUnidade(),
                    moeda.format(ordenados[i].getPreco())
            ));
        }

        mostrarRelatorio("Lista de Preços", relatorio.toString());
    }

    /**
     * Gera e exibe o balanço físico-financeiro dos produtos cadastrados, ordenado por nome, com detalhes de quantidade e valor total.
     * @param estoque
     */
    private static void balancoFisicoFinanceiro(Produto[] estoque) {
        if (contarProdutos(estoque) == 0) {
            JOptionPane.showMessageDialog(null,
                    "Nenhum produto cadastrado.",
                    "Balanço Físico-Financeiro",
                    JOptionPane.INFORMATION_MESSAGE);
            return;
        }

        Produto[] ordenados = copiarNaoNulos(estoque);
        ordenarPorNome(ordenados);

        NumberFormat moeda = NumberFormat.getCurrencyInstance(new Locale("pt", "BR"));

        int totalItens = 0;
        double valorTotalEstoque = 0;

        StringBuilder relatorio = new StringBuilder();
        relatorio.append("BALANÇO FÍSICO-FINANCEIRO\n");
        relatorio.append("--------------------------------------------------------------------------------------\n");
        relatorio.append(String.format(
                "%-22s %-10s %-18s %-12s %-18s%n",
                "Produto", "Unidade", "Preço Unitário", "Quantidade", "Preço Total"
        ));
        relatorio.append("--------------------------------------------------------------------------------------\n");

        for (int i = 0; i < ordenados.length; i++) {
            double precoTotal = ordenados[i].getPreco() * ordenados[i].getQuantidadeEstoque();

            totalItens += ordenados[i].getQuantidadeEstoque();
            valorTotalEstoque += precoTotal;

            relatorio.append(String.format(
                    "%-22s %-10s %-18s %-12d %-18s%n",
                    ordenados[i].getNome(),
                    ordenados[i].getUnidade(),
                    moeda.format(ordenados[i].getPreco()),
                    ordenados[i].getQuantidadeEstoque(),
                    moeda.format(precoTotal)
            ));
        }

        relatorio.append("--------------------------------------------------------------------------------------\n");
        relatorio.append("Total de itens no estoque: ").append(totalItens).append("\n");
        relatorio.append("Valor total do estoque: ").append(moeda.format(valorTotalEstoque)).append("\n");

        mostrarRelatorio("Balanço Físico-Financeiro", relatorio.toString());
    }

    /**
     * Cria um novo vetor contendo apenas os produtos cadastrados (não nulos) para facilitar a ordenação e exibição nos relatórios.
     * subrotina auxiliar
     * @param estoque
     * @return vetor de produtos não nulos
     */
    private static Produto[] copiarNaoNulos(Produto[] estoque) {
        int total = contarProdutos(estoque);
        Produto[] resultado = new Produto[total];
        int pos = 0;
        for (int i = 0; i < estoque.length; i++) {
            if (estoque[i] != null) {
                resultado[pos] = estoque[i];
                pos++;
            }
        }
        return resultado;
    }

    /**
     * Ordena um vetor de produtos por nome em ordem alfabética, ignorando diferenças entre maiúsculas e minúsculas.
     * subrotina auxiliar
     * @param vetor
     */
    private static void ordenarPorNome(Produto[] vetor) {
        Arrays.sort(vetor, Comparator.comparing(Produto::getNome, String.CASE_INSENSITIVE_ORDER));
    }

    /**
     * Exibe um relatório em uma janela de texto formatada, utilizando JTextArea dentro de um JScrollPane para melhor visualização.
     * @param texto
     */
    private static void mostrarRelatorio(String titulo, String texto) {
        JTextArea areaTexto = new JTextArea(texto);
        areaTexto.setEditable(false);
        areaTexto.setFont(new Font("Monospaced", Font.PLAIN, 12));

        JScrollPane scroll = new JScrollPane(areaTexto);
        scroll.setPreferredSize(new java.awt.Dimension(750, 400));

        JOptionPane.showMessageDialog(null, scroll, titulo, JOptionPane.INFORMATION_MESSAGE);
    }
}