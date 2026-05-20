
package com.mycompany.estoquecomercial.Visualizacao;

import com.mycompany.estoquecomercial.Classes.Produto;
import java.text.NumberFormat;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Locale;
import java.util.Scanner;

public class RelatorioVisual {

    public static void exibir(ArrayList<Produto> estoque, Scanner sc) {
        int opcao;

        do {
            System.out.println("\n===== RELATÓRIOS =====");
            System.out.println("1 - Lista de Preços");
            System.out.println("2 - Balanço Físico-Financeiro");
            System.out.println("0 - Retornar");
            System.out.print("Escolha uma opção: ");

            opcao = lerInteiro(sc);

            switch (opcao) {
                case 1:
                    listaDePrecos(estoque);
                    break;

                case 2:
                    balancoFisicoFinanceiro(estoque);
                    break;

                case 0:
                    System.out.println("Retornando ao menu principal...");
                    break;

                default:
                    System.out.println("Opção inválida. Tente novamente.");
                    break;
            }

        } while (opcao != 0);
    }

    private static void listaDePrecos(ArrayList<Produto> estoque) {
        if (estoque.isEmpty()) {
            System.out.println("\nNenhum produto cadastrado.");
            return;
        }

        ArrayList<Produto> produtosOrdenados = new ArrayList<>(estoque);

        Collections.sort(produtosOrdenados, Comparator.comparing(Produto::getNome));

        NumberFormat moeda = NumberFormat.getCurrencyInstance(new Locale("pt", "BR"));

        System.out.println("\n===== LISTA DE PREÇOS =====");
        System.out.printf("%-25s %-15s %-15s%n", "Produto", "Unidade", "Preço");
        System.out.println("----------------------------------------------------------");

        for (Produto produto : produtosOrdenados) {
            System.out.printf(
                "%-25s %-15s %-15s%n",
                produto.getNome(),
                produto.getUnidade(),
                moeda.format(produto.getPreco())
            );
        }
    }

    private static void balancoFisicoFinanceiro(ArrayList<Produto> estoque) {
        if (estoque.isEmpty()) {
            System.out.println("\nNenhum produto cadastrado.");
            return;
        }

        ArrayList<Produto> produtosOrdenados = new ArrayList<>(estoque);

        Collections.sort(produtosOrdenados, Comparator.comparing(Produto::getNome));

        NumberFormat moeda = NumberFormat.getCurrencyInstance(new Locale("pt", "BR"));

        int totalItens = 0;
        double valorTotalEstoque = 0;

        System.out.println("\n===== BALANÇO FÍSICO-FINANCEIRO =====");
        System.out.printf(
            "%-25s %-12s %-18s %-12s %-18s%n",
            "Produto",
            "Unidade",
            "Preço Unitário",
            "Quantidade",
            "Preço Total"
        );

        System.out.println("--------------------------------------------------------------------------------------");

        for (Produto produto : produtosOrdenados) {
            double precoTotal = produto.getPreco() * produto.getQuantidade();

            totalItens += produto.getQuantidade();
            valorTotalEstoque += precoTotal;

            System.out.printf(
                "%-25s %-12s %-18s %-12d %-18s%n",
                produto.getNome(),
                produto.getUnidade(),
                moeda.format(produto.getPreco()),
                produto.getQuantidade(),
                moeda.format(precoTotal)
            );
        }

        System.out.println("--------------------------------------------------------------------------------------");
        System.out.println("Total de itens no estoque: " + totalItens);
        System.out.println("Valor total do estoque: " + moeda.format(valorTotalEstoque));
    }

    private static int lerInteiro(Scanner sc) {
        while (true) {
            try {
                String entrada = sc.nextLine().trim();

                if (entrada.isEmpty()) {
                    continue;
                }

                return Integer.parseInt(entrada);

            } catch (NumberFormatException e) {
                System.out.print("Digite um número válido: ");
            }
        }
    }
}
