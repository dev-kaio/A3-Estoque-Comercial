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

            switch (opcao) {

                case 1:
                    System.out.println("Inclusão");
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
