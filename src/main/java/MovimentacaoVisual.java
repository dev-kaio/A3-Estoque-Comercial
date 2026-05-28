import javax.swing.JOptionPane;

/**
 * Classe responsável por gerenciar as movimentações de entrada e saída de produtos no estoque comercial, utilizando interfaces gráficas para facilitar a interação do usuário.
 */
public class MovimentacaoVisual {

    /**
     * Exibe o menu de movimentação e direciona para as opções de entrada ou saída de produtos.
     * @param estoque
     */
    public static void exibir(Produto[] estoque) {
        int opcao;

        do {
            String menu = "=== MOVIMENTAÇÃO ===\n"
                    + "1 - Entrada\n"
                    + "2 - Saída\n"
                    + "0 - Retornar";

            String entrada = JOptionPane.showInputDialog(null, menu, "Movimentação", JOptionPane.PLAIN_MESSAGE);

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
                case 1 -> registrarEntrada(estoque);
                case 2 -> registrarSaida(estoque);
                case 0 -> mostrarMensagem("Retornando...");
                default -> { if (opcao != -1) mostrarMensagem("Opção inválida!"); }
            }

        } while (opcao != 0);
    }

    /**
     * Registra a entrada de um produto no estoque.
     * @param estoque
     */
    private static void registrarEntrada(Produto[] estoque) {
        mostrarTitulo("Entrada de Produto");

        String nome = lerTexto("Informe o nome do produto:");
        if (nome == null) return;

        Produto produto = buscar(estoque, nome);
        if (produto == null) {
            mostrarMensagem("Produto não encontrado.");
            return;
        }

        int qtdeEntrada = lerQuantidade();
        if (qtdeEntrada < 0) return;

        int qtdeFinal = produto.getQuantidadeEstoque() + qtdeEntrada;

        String resumo = "Produto: " + produto.getNome() + "\n"
                + "Qtde Atual: " + produto.getQuantidadeEstoque() + "\n"
                + "Qtde Entrada: " + qtdeEntrada + "\n"
                + "Qtde Final: " + qtdeFinal + "\n\n"
                + "Confirma entrada?";

        if (confirmar(resumo)) {
            produto.setQuantidadeEstoque(qtdeFinal);
            mostrarMensagem("Entrada registrada com sucesso!");
        } else {
            mostrarMensagem("Entrada cancelada.");
        }
    }

    /**
     * Registra a saída de um produto do estoque, com validação para evitar estoque negativo.
     * @param estoque
     */
    private static void registrarSaida(Produto[] estoque) {
        mostrarTitulo("Saída de Produto");

        String nome = lerTexto("Informe o nome do produto:");
        if (nome == null) return;

        Produto produto = buscar(estoque, nome);
        if (produto == null) {
            mostrarMensagem("Produto não encontrado.");
            return;
        }

        int qtdeSaida = lerQuantidade();
        if (qtdeSaida < 0) return;

        // validação de estoque insuficiente
        if (qtdeSaida > produto.getQuantidadeEstoque()) {
            mostrarMensagem("Estoque insuficiente! Disponível: " + produto.getQuantidadeEstoque());
            return;
        }

        int qtdeFinal = produto.getQuantidadeEstoque() - qtdeSaida;

        String resumo = "Produto: " + produto.getNome() + "\n"
                + "Qtde Atual: " + produto.getQuantidadeEstoque() + "\n"
                + "Qtde Saída: " + qtdeSaida + "\n"
                + "Qtde Final: " + qtdeFinal + "\n\n"
                + "Confirma saída?";

        if (confirmar(resumo)) {
            produto.setQuantidadeEstoque(qtdeFinal);
            mostrarMensagem("Saída registrada com sucesso!");
        } else {
            mostrarMensagem("Saída cancelada.");
        }
    }

    /**
     * Busca um produto no estoque pelo nome, ignorando diferenças de maiúsculas e minúsculas.
     * função auxiliar para evitar repetição de código nas movimentações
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

    /**
     * Lê a quantidade de produtos para entrada ou saída, garantindo que seja um número inteiro positivo e permitindo cancelamento da operação.
     * função auxiliar para evitar repetição de código nas movimentações
     * @return Quantidade válida ou -1 se a operação for cancelada
     */
    private static int lerQuantidade() {
        while (true) {
            String entrada = JOptionPane.showInputDialog(null, "Informe a quantidade:", "Quantidade", JOptionPane.PLAIN_MESSAGE);
            if (entrada == null) {
                mostrarMensagem("Operação cancelada.");
                return -1;
            }
            try {
                int qtd = Integer.parseInt(entrada.trim());
                if (qtd <= 0) {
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
     * Lê um texto do usuário com um prompt personalizado, permitindo cancelamento da operação.
     * função auxiliar para evitar repetição de código nas movimentações
     * @param prompt
     * @return Texto digitado ou null se a operação for cancelada
     */
    private static String lerTexto(String prompt) {
        String valor = JOptionPane.showInputDialog(null, prompt, "Entrada", JOptionPane.PLAIN_MESSAGE);
        if (valor == null) mostrarMensagem("Operação cancelada.");
        return valor;
    }

    /**
     * Exibe uma caixa de diálogo de confirmação com uma mensagem personalizada e retorna true se o usuário confirmar a ação.
     * função auxiliar para evitar repetição de código nas movimentações
     * @param mensagem
     * @return true se o usuário clicar em "Sim", false caso contrário
     */
    private static boolean confirmar(String mensagem) {
        int resposta = JOptionPane.showConfirmDialog(null, mensagem, "Confirmação",
                JOptionPane.YES_NO_OPTION, JOptionPane.QUESTION_MESSAGE);
        return resposta == JOptionPane.YES_OPTION;
    }

    /**
     * Exibe uma mensagem de informação para o usuário.
     * função auxiliar para evitar repetição de código nas movimentações
     * @param mensagem
     */
    private static void mostrarMensagem(String mensagem) {
        JOptionPane.showMessageDialog(null, mensagem, "Informação", JOptionPane.INFORMATION_MESSAGE);
    }

    /**
     * Exibe um título para a seção de movimentação, formatado em caixa alta e com destaque.
     * função auxiliar para evitar repetição de código nas movimentações
     * @param titulo
     */
    private static void mostrarTitulo(String titulo) {
        JOptionPane.showMessageDialog(null, "=== " + titulo.toUpperCase() + " ===",
                titulo, JOptionPane.INFORMATION_MESSAGE);
    }
}