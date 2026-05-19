package com.mycompany.estoquecomercial.ReajusteVisual;

import java.util.ArrayList;
import java.util.List;

public class Main {

    public static void main(String[] args) {

        List<Produto> listaProdutos = new ArrayList<>();

        // Produtos de exemplo
        listaProdutos.add(new Produto("A", 20.0));
        listaProdutos.add(new Produto("B", 10.0));
        listaProdutos.add(new Produto("c", 30.0));

        ReajusteVisual reajuste = new ReajusteVisual();

        reajuste.menuReajuste(listaProdutos);

        System.out.println("\n=== LISTA FINAL DE PRODUTOS ===");

        for (Produto p : listaProdutos) {
            System.out.println(p.getNome() + " - R$ " + p.getPreco());
        }
    }
}