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
                    while (preco <= 0){
                        System.out.println("Informe o preço");
                        preco = sc.nextDouble();
                        if (preco <= 0){
                            System.out.println("Preço Inválido");
                        }
                    }

                    int quantidade = 0;
                    while (quantidade <= 0){
                        System.out.println("Informe a quantidade");
                        quantidade = sc.nextInt();
                        if (quantidade <= 0){
                            System.out.println("Quantidade inválida");
                        }
                    }

                    System.out.println("Informe a unidade de medida");
                    String unidade = sc.nextLine();

                    System.out.println("Você deseja adicionar o produto ao estoque? (S/N): ");
                    String confirma = sc.nextLine();

                    if (confirma.equalsIgnoreCase("S")){
                        Produto novoProduto = new Produto(nome, preco, unidade, quantidade);
                        estoque.add(novoProduto);
                        System.out.println("Produto adicionado.");
                    }else{
                        System.out.println("Inclusão cancelada.");
                    }


                    break;

                case 2:
                    System.out.println("Em breve");
                    break;

                case 3:
                    System.out.println("Consulta");
                    break;

                case 4:
                    System.out.println("Em breve");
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
