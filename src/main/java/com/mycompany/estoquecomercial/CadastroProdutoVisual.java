package com.mycompany.estoquecomercial;

import javax.swing.JOptionPane;


public class CadastroProdutoVisual {

    public static void exibir(Produto[] estoque) {

        int opcao;

        do {
            String menu = "=== CADASTRO DE PRODUTOS ===\n"
                    + "1 - Inclusão\n"
                    + "2 - Alteração\n"
                    + "3 - Consulta\n"
                    + "4 - Exclusão\n"
                    + "0 - Retornar";

            String entrada = JOptionPane.showInputDialog(null, menu, "Menu Principal", JOptionPane.PLAIN_MESSAGE);

            if (entrada == null) {
                opcao = 0;
            } else {
                try {
                    opcao = Integer.parseInt(entrada.trim());
                } catch (NumberFormatException e) {
                    mostrarMensagem("Opção inválida!");
                    opcao = -1;
                }
            }

            switch (opcao) {
                case 1:
                    incluirProduto(estoque);
                    break;

                case 2:
                    alterarProduto(estoque);
                    break;

                case 3:
                    consultarProduto(estoque);
                    break;

                case 4:
                    excluirProduto(estoque);
                    break;

                case 0:
                    mostrarMensagem("Retornando...");
                    break;

                default:
                    if (opcao != -1) {
                        mostrarMensagem("Opção inválida!");
                    }
            }

        } while (opcao != 0);
    }

    // ===================== SUB-ROTINAS DE MENU =====================

    private static void incluirProduto(Produto[] estoque) {
        mostrarTitulo("Inclusão");

        String nome = lerNomeUnico(estoque);
        if (nome == null) return;

        double preco = lerPreco();
        if (preco < 0) return;

        int quantidade = lerQuantidade(false);
        if (quantidade < 0) return;

        String unidade = lerTexto("Informe a unidade de medida:");
        if (unidade == null) return;

        String resumo = "Nome: " + nome + "\nPreço: " + preco
                + "\nUnidade: " + unidade + "\nQuantidade: " + quantidade
                + "\n\nDeseja adicionar o produto ao estoque?";

        if (confirmar(resumo)) {
            
          boolean adicionado = false;

          for (int i = 0; i < estoque.length; i++) {
              if (estoque[i] == null) {
                 estoque[i] = new Produto(nome, preco, unidade, quantidade);
                adicionado = true;
                break;
              }
          }

          if (adicionado) {
                mostrarMensagem("Produto adicionado com sucesso.");
          } else {
            mostrarMensagem("Estoque cheio.");
          }
        } else {
            mostrarMensagem("Inclusão cancelada.");
        }
    }

    private static void alterarProduto(Produto[] estoque) {
        mostrarTitulo("Alteração");

        String nomeAlt = lerTexto("Informe o nome do produto a alterar:");
        if (nomeAlt == null) return;

        Produto pAlt = buscar(estoque, nomeAlt);

        if (pAlt == null) {
            mostrarMensagem("Produto não encontrado.");
            return;
        }

        mostrarMensagem("Dados atuais:\n"
                + "Nome: " + pAlt.getNome() + "\n"
                + "Preço: " + pAlt.getPreco() + "\n"
                + "Unidade: " + pAlt.getUnidade() + "\n"
                + "Quantidade: " + pAlt.getQuantidadeEstoque());

        double novoPreco = lerPreco();
        if (novoPreco < 0) return;

        String novaUnidade = lerTexto("Informe a nova unidade de medida:");
        if (novaUnidade == null) return;

        int novaQtd = lerQuantidade(true);
        if (novaQtd < 0) return;

        String resumo = "Novos dados:\nPreço: " + novoPreco
                + "\nUnidade: " + novaUnidade
                + "\nQuantidade: " + novaQtd
                + "\n\nDeseja salvar as alterações?";

        if (confirmar(resumo)) {
            pAlt.setPreco(novoPreco);
            pAlt.setUnidade(novaUnidade);
            pAlt.setQuantidadeEstoque(novaQtd);
            mostrarMensagem("Produto alterado com sucesso.");
        } else {
            mostrarMensagem("Alteração cancelada.");
        }
    }

    private static void consultarProduto(Produto[] estoque) {
        mostrarTitulo("Consulta");

        boolean vazio = true;
        for (Produto p : estoque){
            if (p != null) {
                vazio = false;
                break;
            }
        }

        if (vazio) {
            mostrarMensagem("Nenhum produto cadastrado.");
            return;
        }

        String nomeCons = lerTexto("Informe o nome do produto a consultar (ou deixe vazio para listar todos):");
        if (nomeCons == null) return;

        if (nomeCons.trim().isEmpty()) {
            listarTodos(estoque);
        } else {
            Produto pCons = buscar(estoque, nomeCons);
            if (pCons == null) {
                mostrarMensagem("Produto não encontrado.");
            } else {
                mostrarMensagem("Dados do produto:\n"
                        + "Nome: " + pCons.getNome() + "\n"
                        + "Preço: " + pCons.getPreco() + "\n"
                        + "Unidade: " + pCons.getUnidade() + "\n"
                        + "Quantidade: " + pCons.getQuantidadeEstoque());
            }
        }
    }

    private static void excluirProduto(Produto[] estoque) {
        mostrarTitulo("Exclusão");

        String nomeExc = lerTexto("Informe o nome do produto a excluir:");
        if (nomeExc == null) return;

        Produto pExc = buscar(estoque, nomeExc);

        if (pExc == null) {
            mostrarMensagem("Produto não encontrado.");
            return;
        }

        String resumo = "Dados do produto:\n"
                + "Nome: " + pExc.getNome() + "\n"
                + "Preço: " + pExc.getPreco() + "\n"
                + "Unidade: " + pExc.getUnidade() + "\n"
                + "Quantidade: " + pExc.getQuantidadeEstoque()
                + "\n\nDeseja excluir o produto?";

        if (confirmar(resumo)) {

            for (int i = 0; i < estoque.length; i++){
                if (estoque[i] == pExc) {
                    estoque[i] = null;
                    break;
                    
                }
            }
            mostrarMensagem("Produto removido com sucesso.");
        } else {
            mostrarMensagem("Exclusão cancelada.");
        }
    }

    // ===================== SUB-ROTINAS AUXILIARES =====================

    /** Exibe título de seção via JOptionPane. */
    private static void mostrarTitulo(String titulo) {
        JOptionPane.showMessageDialog(null, "=== " + titulo.toUpperCase() + " ===",
                titulo, JOptionPane.INFORMATION_MESSAGE);
    }

    /** Exibe mensagem simples via JOptionPane. */
    private static void mostrarMensagem(String mensagem) {
        JOptionPane.showMessageDialog(null, mensagem, "Informação", JOptionPane.INFORMATION_MESSAGE);
    }

    /** Lê uma String via JOptionPane. Retorna null se cancelado. */
    private static String lerTexto(String prompt) {
        String valor = JOptionPane.showInputDialog(null, prompt, "Entrada", JOptionPane.PLAIN_MESSAGE);
        if (valor == null) {
            mostrarMensagem("Operação cancelada.");
        }
        return valor;
    }

    /**
     * Lê um nome que ainda não esteja cadastrado no estoque.
     * Retorna null se o usuário cancelar.
     */
    private static String lerNomeUnico(Produto[] estoque) {
        while (true) {
            String nome = lerTexto("Informe o nome do produto:");
            if (nome == null) return null;

            nome = nome.trim();
            if (nome.isEmpty()) {
                mostrarMensagem("Nome inválido. Tente novamente.");
                continue;
            }

            boolean existe = false;
            for (Produto e : estoque) {
                if (e != null && e.getNome().equalsIgnoreCase(nome)) {
                    mostrarMensagem("Produto '" + nome + "' já está em estoque. Informe outro nome.");
                    existe = true;
                    break;
                }
            }

            if (!existe) return nome;
        }
    }

    /**
     * Lê um preço válido (maior que 0) via JOptionPane.
     * Retorna -1 se o usuário cancelar.
     */
    private static double lerPreco() {
        while (true) {
            String entrada = JOptionPane.showInputDialog(null, "Informe o preço:", "Preço", JOptionPane.PLAIN_MESSAGE);
            if (entrada == null) {
                mostrarMensagem("Operação cancelada.");
                return -1;
            }
            try {
                double preco = Double.parseDouble(entrada.replace(",", ".").trim());
                if (preco <= 0) {
                    mostrarMensagem("Preço inválido. Deve ser maior que zero.");
                } else {
                    return preco;
                }
            } catch (NumberFormatException e) {
                mostrarMensagem("Valor inválido. Digite um número.");
            }
        }
    }

    /**
     * Lê uma quantidade válida via JOptionPane.
     * @param aceitaZero se true, aceita 0 (útil para alteração); se false, exige > 0 (inclusão).
     * Retorna -1 se o usuário cancelar.
     */
    private static int lerQuantidade(boolean aceitaZero) {
        while (true) {
            String entrada = JOptionPane.showInputDialog(null, "Informe a quantidade:", "Quantidade", JOptionPane.PLAIN_MESSAGE);
            if (entrada == null) {
                mostrarMensagem("Operação cancelada.");
                return -1;
            }
            try {
                int qtd = Integer.parseInt(entrada.trim());
                if (aceitaZero && qtd < 0) {
                    mostrarMensagem("Quantidade inválida. Deve ser zero ou maior.");
                } else if (!aceitaZero && qtd <= 0) {
                    mostrarMensagem("Quantidade inválida. Deve ser maior que zero.");
                } else {
                    return qtd;
                }
            } catch (NumberFormatException e) {
                mostrarMensagem("Valor inválido. Digite um número inteiro.");
            }
        }
    }

    /**
     * Exibe caixa de confirmação Sim/Não.
     * Retorna true se o usuário confirmar (Sim).
     */
    private static boolean confirmar(String mensagem) {
        int resposta = JOptionPane.showConfirmDialog(null, mensagem, "Confirmação",
                JOptionPane.YES_NO_OPTION, JOptionPane.QUESTION_MESSAGE);
        return resposta == JOptionPane.YES_OPTION;
    }

    /** Lista todos os produtos cadastrados em uma única mensagem. */
    private static void listarTodos(Produto[] estoque) {
        StringBuilder sb = new StringBuilder("=== PRODUTOS CADASTRADOS ===\n\n");

        int contador = 1;

        for (int i = 0; i < estoque.length; i++) {

            if (estoque[i] != null) {
                
                Produto p = estoque[i];

                sb.append(contador).append(". ").append(p.getNome())
                    .append(" | Preço: ").append(p.getPreco())
                    .append(" | Unidade: ").append(p.getUnidade())
                    .append(" | Qtd: ").append(p.getQuantidadeEstoque())
                    .append("\n");

                contador++;
            }
        }
        mostrarMensagem(sb.toString()); 
    
    }

    /** Busca um produto pelo nome (case-insensitive). */
    private static Produto buscar(Produto[] estoque, String nome) {
        for (Produto p : estoque) {
            if (p != null && p.getNome().equalsIgnoreCase(nome)) {
                return p;
            }
        }
        return null;
    }
}