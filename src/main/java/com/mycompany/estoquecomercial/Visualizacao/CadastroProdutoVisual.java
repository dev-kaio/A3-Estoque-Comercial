package com.mycompany.estoquecomercial.Visualizacao;

import com.mycompany.estoquecomercial.Classes.Produto;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class CadastroProdutoVisual {


    public static void exibir(ArrayList<Produto> estoque, Scanner sc) {

        int opcao;

        do {

            System.out.println("\n=== CADASTRO DE PRODUTOS ===");
            System.out.println("1 - Inclusão");
            System.out.println("2 - Alteração");
            System.out.println("3 - Consulta");
            System.out.println("4 - Exclusão");
            System.out.println("0 - Retornar");

            System.out.print("Escolha uma opção: ");
            opcao = sc.nextInt();
            sc.nextLine();

            switch (opcao) {

                case 1:
                    System.out.println("===Inclusão===");
                    boolean existe;
                    String nome;

                    do {
                        existe = false;

                        System.out.println("Informe o nome");
                        nome = sc.nextLine();

                        for (Produto e : estoque) {
                            if (e.getNome().equalsIgnoreCase(nome)) {
                                System.out.println("Produto já em estoque");
                                existe = true;
                            }
                        }
                    } while (existe);

                    double preco = 0;
                    while (preco <= 0) {
                        System.out.println("Informe o preço");
                        preco = sc.nextDouble();
                        if (preco <= 0) {
                            System.out.println("Preço Inválido");
                        }
                    }

                    int quantidade = 0;
                    while (quantidade <= 0) {
                        System.out.println("Informe a quantidade");
                        quantidade = sc.nextInt();
                        if (quantidade <= 0) {
                            System.out.println("Quantidade inválida");
                        }
                    }

                    sc.nextLine();
                    System.out.println("Informe a unidade de medida");
                    String unidade = sc.nextLine();

                    System.out.println("Você deseja adicionar o produto ao estoque? (S/N): ");
                    String confirma = sc.nextLine();

                    if (confirma.equalsIgnoreCase("S")) {
                        Produto novoProduto = new Produto(nome, preco, unidade, quantidade);
                        estoque.add(novoProduto);
                        System.out.println("Produto adicionado.");
                    } else {
                        System.out.println("Inclusão cancelada.");
                    }


                    break;

                case 2:
                    System.out.println("===Alteração===");

                    System.out.println("Informe o nome do produto a alterar");
                    String nomeAlt = sc.nextLine();

                    Produto pAlt = buscar(estoque, nomeAlt);

                    if (pAlt == null) {
                        System.out.println("Produto não encontrado.");
                    } else {
                        System.out.println("Dados atuais:");
                        System.out.println("Nome: " + pAlt.getNome());
                        System.out.println("Preço: " + pAlt.getPreco());
                        System.out.println("Unidade: " + pAlt.getUnidade());
                        System.out.println("Quantidade: " + pAlt.getQuantidadeEstoque());

                        double novoPreco = 0;
                        while (novoPreco <= 0) {
                            System.out.println("Informe o novo preço");
                            novoPreco = sc.nextDouble();
                            if (novoPreco <= 0) {
                                System.out.println("Preço inválido");
                            }
                        }
                        sc.nextLine();

                        System.out.println("Informe a nova unidade de medida");
                        String novaUnidade = sc.nextLine();

                        int novaQtd = -1;
                        while (novaQtd < 0) {
                            System.out.println("Informe a nova quantidade");
                            novaQtd = sc.nextInt();
                            if (novaQtd < 0) {
                                System.out.println("Quantidade inválida");
                            }
                        }
                        sc.nextLine();

                        System.out.println("Você deseja salvar as alterações? (S/N): ");
                        String confirmaAlt = sc.nextLine();

                        if (confirmaAlt.equalsIgnoreCase("S")) {
                            pAlt.setPreco(novoPreco);
                            pAlt.setUnidade(novaUnidade);
                            pAlt.setQuantidadeEstoque(novaQtd);
                            System.out.println("Produto alterado.");
                        } else {
                            System.out.println("Alteração cancelada.");
                        }
                    }
                    break;

                case 3:
                    System.out.println("Consulta");
                    break;

                case 4:
                    System.out.println("===Exclusão===");

                    System.out.println("Informe o nome do produto a excluir");
                    String nomeExc = sc.nextLine();

                    Produto pExc = buscar(estoque, nomeExc);

                    if (pExc == null) {
                        System.out.println("Produto não encontrado.");
                    } else {
                        System.out.println("Dados do produto:");
                        System.out.println("Nome: " + pExc.getNome());
                        System.out.println("Preço: " + pExc.getPreco());
                        System.out.println("Unidade: " + pExc.getUnidade());
                        System.out.println("Quantidade: " + pExc.getQuantidadeEstoque());

                        System.out.println("Você deseja excluir o produto? (S/N): ");
                        String confirmaExc = sc.nextLine();

                        if (confirmaExc.equalsIgnoreCase("S")) {
                            estoque.remove(pExc);
                            System.out.println("Produto removido.");
                        } else {
                            System.out.println("Exclusão cancelada.");
                        }
                    }
                    break;

                case 0:
                    System.out.println("Retornando...");
                    break;

                default:
                    System.out.println("Opção inválida!");
            }

        } while (opcao != 0);

    }

    private static Produto buscar(List<Produto> lista, String nome) {

        for (Produto p : lista) {

            if (p.getNome().equalsIgnoreCase(nome)) {
                return p;
            }

        }

        return null;
    }
}
