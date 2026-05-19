package com.mycompany.estoquecomercial.ReajusteVisual;

import java.util.Scanner;
import java.util.List;

public class ReajusteVisual {

    private Scanner scanner;

    public ReajusteVisual() {
        scanner = new Scanner(System.in);
    }

    public void menuReajuste(List<Produto> listaProdutos) {

        String continuar;

        do {
            System.out.println("\n===== REAJUSTE DE PREÇOS =====");
            System.out.println("1 - Reajustar um produto");
            System.out.println("2 - Reajustar todos os produtos");
            System.out.print("Escolha uma opção: ");

            int opcao = scanner.nextInt();
            scanner.nextLine();

            switch (opcao) {

                case 1:
                    reajustarProduto(listaProdutos);
                    break;

                case 2:
                    reajustarTodos(listaProdutos);
                    break;

                default:
                    System.out.println("Opção inválida.");
            }

            System.out.print("\nDeseja fazer novo reajuste? (S/N): ");
            continuar = scanner.nextLine();

        } while (continuar.equalsIgnoreCase("S"));

    }

    private void reajustarProduto(List<Produto> listaProdutos) {

        System.out.print("\nDigite o nome do produto: ");
        String nome = scanner.nextLine();

        Produto produtoEncontrado = null;

        for (Produto p : listaProdutos) {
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
        double percentual = scanner.nextDouble();
        scanner.nextLine();

        double novoPreco = produtoEncontrado.getPreco() * (1 + percentual / 100);

        System.out.println("Novo preço calculado: R$ " + novoPreco);

        System.out.print("Confirma reajuste? (S/N): ");
        String confirma = scanner.nextLine();

        if (confirma.equalsIgnoreCase("S")) {

            produtoEncontrado.setPreco(novoPreco);

            System.out.println("Preço atualizado com sucesso.");
        } else {
            System.out.println("Reajuste cancelado.");
        }
    }

    private void reajustarTodos(List<Produto> listaProdutos) {

        System.out.print("\nDigite o percentual de reajuste geral: ");
        double percentual = scanner.nextDouble();
        scanner.nextLine();

        System.out.print("Confirma reajuste para TODOS os produtos? (S/N): ");
        String confirma = scanner.nextLine();

        if (confirma.equalsIgnoreCase("S")) {

            for (Produto p : listaProdutos) {

                double novoPreco = p.getPreco() * (1 + percentual / 100);

                p.setPreco(novoPreco);
            }

            System.out.println("Todos os produtos foram reajustados.");
        } else {
            System.out.println("Reajuste geral cancelado.");
        }
    }
}
