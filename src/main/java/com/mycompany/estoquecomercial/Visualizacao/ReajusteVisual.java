package com.mycompany.estoquecomercial.Visualizacao;

import com.mycompany.estoquecomercial.Classes.Produto;

import java.util.ArrayList;
import java.util.Scanner;

public class ReajusteVisual {
    public static void exibir(ArrayList<Produto> estoque, Scanner sc) {
        String continuar;

        do {
            System.out.println("\n===== REAJUSTE DE PREÇOS =====");
            System.out.println("1 - Reajustar um produto");
            System.out.println("2 - Reajustar todos os produtos");
            System.out.print("Escolha uma opção: ");

            int opcao = sc.nextInt();
            sc.nextLine();

            switch (opcao) {

                case 1:
                    reajustarProduto(estoque, sc);
                    break;

                case 2:
                    reajustarTodos(estoque, sc);
                    break;

                default:
                    System.out.println("Opção inválida.");
            }

            System.out.print("\nDeseja fazer novo reajuste? (S/N): ");
            continuar = sc.nextLine();

        } while (continuar.equalsIgnoreCase("S"));

    }

    private static void reajustarProduto(ArrayList<Produto> estoque, Scanner sc) {

        System.out.print("\nDigite o nome do produto: ");
        String nome = sc.nextLine();

        Produto produtoEncontrado = null;

        for (Produto p : estoque) {
            if (p.getNome().equalsIgnoreCase(nome)) {
                produtoEncontrado = p;
                break;
            }
        }

        if (produtoEncontrado == null) {
            System.out.println("Produto não encontrado.");
            return;
        }

        System.out.println("\nProduto encontrado:");
        System.out.println("Nome: " + produtoEncontrado.getNome());
        System.out.println("Preço atual: R$ " + produtoEncontrado.getPreco());

        System.out.print("Digite o percentual de reajuste: ");
        double percentual = sc.nextDouble();
        sc.nextLine();

        double novoPreco = produtoEncontrado.getPreco() * (1 + percentual / 100);

        System.out.println("Novo preço calculado: R$ " + novoPreco);

        System.out.print("Confirma reajuste? (S/N): ");
        String confirma = sc.nextLine();

        if (confirma.equalsIgnoreCase("S")) {

            produtoEncontrado.setPreco(novoPreco);

            System.out.println("Preço atualizado com sucesso.");
        } else {
            System.out.println("Reajuste cancelado.");
        }
    }

    private static void reajustarTodos(ArrayList<Produto> estoque, Scanner sc) {

        System.out.print("\nDigite o percentual de reajuste geral: ");
        double percentual = sc.nextDouble();
        sc.nextLine();

        System.out.print("Confirma reajuste para TODOS os produtos? (S/N): ");
        String confirma = sc.nextLine();

        if (confirma.equalsIgnoreCase("S")) {

            for (Produto p : estoque) {

                double novoPreco = p.getPreco() * (1 + percentual / 100);

                p.setPreco(novoPreco);
            }

            System.out.println("Todos os produtos foram reajustados.");
        } else {
            System.out.println("Reajuste geral cancelado.");
        }
    }
}
