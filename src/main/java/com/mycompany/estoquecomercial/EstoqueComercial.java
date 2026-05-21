package com.mycompany.estoquecomercial;

import javax.swing.*;
import java.util.ArrayList;
import java.util.Scanner;

public class EstoqueComercial {

    public static void main(String[] args) {
        ArrayList<Produto> estoque = new ArrayList<>();
        Scanner sc = new Scanner(System.in);

        exibirMenu(estoque, sc);
    }

    public static void exibirMenu(ArrayList<Produto> estoque, Scanner sc) {
        int opcao;

        do {
            String menu = """
                    ===== MENU PRINCIPAL =====
                    1 - Cadastrar Produto
                    2 - Movimentação
                    3 - Reajuste de Preços
                    4 - Relatórios
                    0 - Finalizar
                    
                    Digite a opção desejada:
                    """;

            opcao = Integer.parseInt(JOptionPane.showInputDialog(menu));

            switch (opcao) {
                case 1 -> CadastroProdutoVisual.exibir(estoque);
                // case 2 -> movimentacao(estoque, sc);
                case 3 -> ReajusteVisual.exibir(estoque, sc);
                case 4 -> RelatorioVisual.exibir(estoque, sc);
                case 0 -> JOptionPane.showMessageDialog(null, "Sistema finalizado.");
                default -> JOptionPane.showMessageDialog(null, "Opção inválida!");
            }

        } while (opcao != 0);

        sc.close();
    }
}
