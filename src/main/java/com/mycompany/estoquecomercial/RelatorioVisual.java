package com.mycompany.estoquecomercial;

import com.mycompany.estoquecomercial.Produto;

import java.awt.Font;
import java.text.NumberFormat;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Locale;
import javax.swing.JOptionPane;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;

public class RelatorioVisual {

    public static void exibir(ArrayList<Produto> estoque) {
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

            if (opcao == null) {
                return;
            }

            switch (opcao.trim()) {
                case "1":
                    listaDePrecos(estoque);
                    break;

                case "2":
                    balancoFisicoFinanceiro(estoque);
                    break;

                case "0":
                    JOptionPane.showMessageDialog(
                            null,
                            "Retornando ao menu principal...",
                            "Relatórios",
                            JOptionPane.INFORMATION_MESSAGE
                    );
                    break;

                default:
                    JOptionPane.showMessageDialog(
                            null,
                            "Opção inválida. Tente novamente.",
                            "Erro",
                            JOptionPane.ERROR_MESSAGE
                    );
                    break;
            }

        } while (!opcao.trim().equals("0"));
    }

    private static void listaDePrecos(ArrayList<Produto> estoque) {
        if (estoque.isEmpty()) {
            JOptionPane.showMessageDialog(
                    null,
                    "Nenhum produto cadastrado.",
                    "Lista de Preços",
                    JOptionPane.INFORMATION_MESSAGE
            );
            return;
        }

        ArrayList<Produto> produtosOrdenados = new ArrayList<>(estoque);

        Collections.sort(
                produtosOrdenados,
                Comparator.comparing(Produto::getNome, String.CASE_INSENSITIVE_ORDER)
        );

        NumberFormat moeda = NumberFormat.getCurrencyInstance(new Locale("pt", "BR"));

        StringBuilder relatorio = new StringBuilder();

        relatorio.append("LISTA DE PREÇOS\n");
        relatorio.append("------------------------------------------------------------\n");
        relatorio.append(String.format("%-25s %-15s %-15s%n", "Produto", "Unidade", "Preço"));
        relatorio.append("------------------------------------------------------------\n");

        for (Produto produto : produtosOrdenados) {
            relatorio.append(String.format(
                    "%-25s %-15s %-15s%n",
                    produto.getNome(),
                    produto.getUnidade(),
                    moeda.format(produto.getPreco())
            ));
        }

        mostrarRelatorio("Lista de Preços", relatorio.toString());
    }

    private static void balancoFisicoFinanceiro(ArrayList<Produto> estoque) {
        if (estoque.isEmpty()) {
            JOptionPane.showMessageDialog(
                    null,
                    "Nenhum produto cadastrado.",
                    "Balanço Físico-Financeiro",
                    JOptionPane.INFORMATION_MESSAGE
            );
            return;
        }

        ArrayList<Produto> produtosOrdenados = new ArrayList<>(estoque);

        Collections.sort(
                produtosOrdenados,
                Comparator.comparing(Produto::getNome, String.CASE_INSENSITIVE_ORDER)
        );

        NumberFormat moeda = NumberFormat.getCurrencyInstance(new Locale("pt", "BR"));

        int totalItens = 0;
        double valorTotalEstoque = 0;

        StringBuilder relatorio = new StringBuilder();

        relatorio.append("BALANÇO FÍSICO-FINANCEIRO\n");
        relatorio.append("--------------------------------------------------------------------------------------\n");
        relatorio.append(String.format(
                "%-22s %-10s %-18s %-12s %-18s%n",
                "Produto",
                "Unidade",
                "Preço Unitário",
                "Quantidade",
                "Preço Total"
        ));
        relatorio.append("--------------------------------------------------------------------------------------\n");

        for (Produto produto : produtosOrdenados) {
            double precoTotal = produto.getPreco() * produto.getQuantidadeEstoque();

            totalItens += produto.getQuantidadeEstoque();
            valorTotalEstoque += precoTotal;

            relatorio.append(String.format(
                    "%-22s %-10s %-18s %-12d %-18s%n",
                    produto.getNome(),
                    produto.getUnidade(),
                    moeda.format(produto.getPreco()),
                    produto.getQuantidadeEstoque(),
                    moeda.format(precoTotal)
            ));
        }

        relatorio.append("--------------------------------------------------------------------------------------\n");
        relatorio.append("Total de itens no estoque: ").append(totalItens).append("\n");
        relatorio.append("Valor total do estoque: ").append(moeda.format(valorTotalEstoque)).append("\n");

        mostrarRelatorio("Balanço Físico-Financeiro", relatorio.toString());
    }

    private static void mostrarRelatorio(String titulo, String texto) {
        JTextArea areaTexto = new JTextArea(texto);
        areaTexto.setEditable(false);
        areaTexto.setFont(new Font("Monospaced", Font.PLAIN, 12));

        JScrollPane scroll = new JScrollPane(areaTexto);
        scroll.setPreferredSize(new java.awt.Dimension(750, 400));

        JOptionPane.showMessageDialog(
                null,
                scroll,
                titulo,
                JOptionPane.INFORMATION_MESSAGE
        );
    }
}
