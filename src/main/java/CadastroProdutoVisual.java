import javax.swing.JOptionPane;

/**
 * Classe responsável por gerenciar a interface de cadastro de produtos, permitindo ao usuário incluir, alterar, consultar e excluir produtos do estoque de forma interativa e amigável utilizando JOptionPane para as interações.
 */
public class CadastroProdutoVisual {

    /**
     * Exibe o menu de cadastro de produtos e direciona para as funcionalidades correspondentes.
     *
     * @param estoque
     */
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

    /**
     * Realiza a inclusão de um novo produto no estoque, garantindo que o nome seja único e validando os dados de entrada.
     *
     * @param estoque
     */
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

    /**
     * Permite alterar os dados de um produto existente, buscando-o pelo nome e validando as novas informações antes de salvar as alterações.
     *
     * @param estoque
     */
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

    /**
     * Permite consultar um produto pelo nome ou listar todos os produtos cadastrados, exibindo suas informações de forma clara e organizada.
     *
     * @param estoque
     */
    private static void consultarProduto(Produto[] estoque) {
        mostrarTitulo("Consulta");

        boolean vazio = true;
        for (Produto p : estoque) {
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

    /**
     * Permite excluir um produto do estoque, buscando-o pelo nome e solicitando confirmação antes de realizar a exclusão, garantindo que o usuário tenha a chance de revisar os dados do produto antes de removê-lo definitivamente.
     *
     * @param estoque
     */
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

            for (int i = 0; i < estoque.length; i++) {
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

    /**
     * Exibe um título de seção usando JOptionPane para destacar a funcionalidade atual do menu.
     *
     * @param titulo
     */
    private static void mostrarTitulo(String titulo) {
        JOptionPane.showMessageDialog(null, "=== " + titulo.toUpperCase() + " ===",
                titulo, JOptionPane.INFORMATION_MESSAGE);
    }


    /**
     * Exibe uma mensagem informativa usando JOptionPane, centralizando a comunicação com o usuário e garantindo que as informações sejam apresentadas de forma clara e destacada.
     *
     * @param mensagem
     */
    private static void mostrarMensagem(String mensagem) {
        JOptionPane.showMessageDialog(null, mensagem, "Informação", JOptionPane.INFORMATION_MESSAGE);
    }

    /**
     * Lê um texto do usuário usando JOptionPane, exibindo um prompt personalizado e retornando o valor digitado. Se o usuário cancelar a entrada, retorna null e exibe uma mensagem de cancelamento.
     *
     * @param prompt
     * @return Texto digitado ou null se a operação for cancelada
     */
    private static String lerTexto(String prompt) {
        String valor = JOptionPane.showInputDialog(null, prompt, "Entrada", JOptionPane.PLAIN_MESSAGE);
        if (valor == null) {
            mostrarMensagem("Operação cancelada.");
        }
        return valor;
    }


    /**
     * Lê um nome de produto garantindo que seja único no estoque, utilizando JOptionPane para solicitar a entrada do usuário. Se o nome já existir, exibe uma mensagem de erro e solicita um novo nome até que seja válido ou o usuário cancele a operação.
     *
     * @param estoque
     * @return Nome único ou null se a operação for cancelada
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
     * Lê um preço válido (maior que 0) via JOptionPane, garantindo que o valor seja numérico e positivo. Se o usuário cancelar a entrada, retorna -1 e exibe uma mensagem de cancelamento.
     *
     * @return Preço válido ou -1 se a operação for cancelada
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
     * Lê uma quantidade válida (maior que 0 ou zero dependendo do parâmetro) via JOptionPane.
     *
     * @param aceitaZero
     * @return Quantidade válida ou -1 se a operação for cancelada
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
     * Exibe uma caixa de diálogo de confirmação com a mensagem fornecida e retorna true se o usuário clicar em "Sim" ou false se clicar em "Não".
     *
     * @param mensagem
     * @return true se o usuário confirmar a ação, false caso contrário
     */
    private static boolean confirmar(String mensagem) {
        int resposta = JOptionPane.showConfirmDialog(null, mensagem, "Confirmação",
                JOptionPane.YES_NO_OPTION, JOptionPane.QUESTION_MESSAGE);
        return resposta == JOptionPane.YES_OPTION;
    }


    /**
     * Lista todos os produtos cadastrados no estoque, exibindo suas informações de forma organizada. Se não houver produtos, exibe uma mensagem informando que o estoque está vazio.
     *
     * @param estoque
     */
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

    /**
     * Busca um produto pelo nome, ignorando maiúsculas/minúsculas. Retorna o produto encontrado ou null se não existir.
     *
     * @param estoque
     * @param nome
     * @return Produto encontrado ou null se não existir
     */
    private static Produto buscar(Produto[] estoque, String nome) {
        for (Produto p : estoque) {
            if (p != null && p.getNome().equalsIgnoreCase(nome)) {
                return p;
            }
        }
        return null;
    }
}