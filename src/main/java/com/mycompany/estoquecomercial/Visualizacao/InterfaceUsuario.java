package com.mycompany.estoquecomercial.Visualizacao;

import java.text.NumberFormat;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Locale;
import java.util.Scanner;

/**
 * Membro 6 - Desenvolvimento da Interface de Usuario (UI)
 *
 * Interface em linha de comando para cadastro, movimentacao e relatorios
 * de um sistema simples de estoque comercial sem banco de dados.
 */
public class InterfaceUsuario {

    private static final Scanner sc = new Scanner(System.in);
    private static final ArrayList<Categoria> categorias = new ArrayList<>();
    private static final ArrayList<Produto> produtos = new ArrayList<>();
    private static final ArrayList<Movimentacao> movimentacoes = new ArrayList<>();

    private static final NumberFormat moeda = NumberFormat.getCurrencyInstance(new Locale("pt", "BR"));
    private static final DateTimeFormatter formatoData = DateTimeFormatter.ofPattern("dd/MM/yyyy");

    public static void main(String[] args) {
        carregarDadosExemplo();
        exibirMenuPrincipal();
    }

    private static void exibirMenuPrincipal() {
        int opcao;

        do {
            limparEspacoVisual();
            System.out.println("============================================");
            System.out.println("      SISTEMA DE CONTROLE DE ESTOQUE        ");
            System.out.println("============================================");
            System.out.println("1 - Cadastro de categorias");
            System.out.println("2 - Cadastro de produtos");
            System.out.println("3 - Movimentacao de estoque");
            System.out.println("4 - Relatorios");
            System.out.println("5 - Testes de usabilidade");
            System.out.println("0 - Sair");
            System.out.println("--------------------------------------------");
            opcao = lerInteiro("Escolha uma opcao: ");

            switch (opcao) {
                case 1:
                    menuCategorias();
                    break;
                case 2:
                    menuProdutos();
                    break;
                case 3:
                    menuMovimentacao();
                    break;
                case 4:
                    menuRelatorios();
                    break;
                case 5:
                    exibirTestesUsabilidade();
                    break;
                case 0:
                    System.out.println("Sistema finalizado com sucesso.");
                    break;
                default:
                    mensagemErro("Opcao invalida. Tente novamente.");
                    pausar();
                    break;
            }
        } while (opcao != 0);
    }

    private static void menuCategorias() {
        int opcao;

        do {
            limparEspacoVisual();
            System.out.println("========== CADASTRO DE CATEGORIAS ==========");
            System.out.println("1 - Cadastrar categoria");
            System.out.println("2 - Listar categorias");
            System.out.println("0 - Voltar");
            System.out.println("--------------------------------------------");
            opcao = lerInteiro("Escolha uma opcao: ");

            switch (opcao) {
                case 1:
                    cadastrarCategoria();
                    break;
                case 2:
                    listarCategorias();
                    break;
                case 0:
                    break;
                default:
                    mensagemErro("Opcao invalida.");
                    pausar();
                    break;
            }
        } while (opcao != 0);
    }

    private static void cadastrarCategoria() {
        limparEspacoVisual();
        System.out.println("========== NOVA CATEGORIA ==========");

        String nome = lerTextoObrigatorio("Nome da categoria: ");

        if (buscarCategoria(nome) != null) {
            mensagemErro("Ja existe uma categoria com esse nome.");
            pausar();
            return;
        }

        if (confirmar("Deseja cadastrar esta categoria? (S/N): ")) {
            categorias.add(new Categoria(nome));
            mensagemSucesso("Categoria cadastrada com sucesso.");
        } else {
            mensagemAviso("Cadastro cancelado.");
        }

        pausar();
    }

    private static void listarCategorias() {
        limparEspacoVisual();
        System.out.println("========== CATEGORIAS CADASTRADAS ==========");

        if (categorias.isEmpty()) {
            mensagemAviso("Nenhuma categoria cadastrada.");
        } else {
            categorias.sort(Comparator.comparing(Categoria::getNome, String.CASE_INSENSITIVE_ORDER));

            for (int i = 0; i < categorias.size(); i++) {
                System.out.printf("%d - %s%n", i + 1, categorias.get(i).getNome());
            }
        }

        pausar();
    }

    private static void menuProdutos() {
        int opcao;

        do {
            limparEspacoVisual();
            System.out.println("=========== CADASTRO DE PRODUTOS ===========");
            System.out.println("1 - Cadastrar produto");
            System.out.println("2 - Consultar produto");
            System.out.println("3 - Listar produtos");
            System.out.println("0 - Voltar");
            System.out.println("--------------------------------------------");
            opcao = lerInteiro("Escolha uma opcao: ");

            switch (opcao) {
                case 1:
                    cadastrarProduto();
                    break;
                case 2:
                    consultarProduto();
                    break;
                case 3:
                    listarProdutos();
                    break;
                case 0:
                    break;
                default:
                    mensagemErro("Opcao invalida.");
                    pausar();
                    break;
            }
        } while (opcao != 0);
    }

    private static void cadastrarProduto() {
        limparEspacoVisual();
        System.out.println("============ NOVO PRODUTO ============");

        if (categorias.isEmpty()) {
            mensagemAviso("Cadastre ao menos uma categoria antes de cadastrar produtos.");
            pausar();
            return;
        }

        String nome = lerTextoObrigatorio("Nome do produto: ");

        if (buscarProduto(nome) != null) {
            mensagemErro("Ja existe um produto com esse nome.");
            pausar();
            return;
        }

        double preco = lerDoubleMaiorQueZero("Preco do produto: R$ ");
        String unidade = lerTextoObrigatorio("Unidade de medida (ex: un, kg, cx): ");
        int quantidade = lerInteiroMinimo("Quantidade inicial: ", 0);
        Categoria categoria = selecionarCategoria();

        Produto produto = new Produto(nome, preco, unidade, quantidade, categoria);

        System.out.println("\nResumo do produto:");
        imprimirProduto(produto);

        if (confirmar("Confirmar cadastro? (S/N): ")) {
            produtos.add(produto);
            mensagemSucesso("Produto cadastrado com sucesso.");
        } else {
            mensagemAviso("Cadastro cancelado.");
        }

        pausar();
    }

    private static void consultarProduto() {
        limparEspacoVisual();
        System.out.println("=========== CONSULTA DE PRODUTO ===========");

        String nome = lerTextoObrigatorio("Digite o nome do produto: ");
        Produto produto = buscarProduto(nome);

        if (produto == null) {
            mensagemErro("Produto nao encontrado.");
        } else {
            imprimirProduto(produto);
        }

        pausar();
    }

    private static void listarProdutos() {
        limparEspacoVisual();
        System.out.println("============ PRODUTOS CADASTRADOS ============");

        if (produtos.isEmpty()) {
            mensagemAviso("Nenhum produto cadastrado.");
        } else {
            ArrayList<Produto> lista = new ArrayList<>(produtos);
            lista.sort(Comparator.comparing(Produto::getNome, String.CASE_INSENSITIVE_ORDER));

            System.out.printf("%-22s %-16s %-10s %-12s %-10s%n", "Produto", "Categoria", "Unidade", "Preco", "Qtd");
            System.out.println("----------------------------------------------------------------------");

            for (Produto produto : lista) {
                System.out.printf(
                    "%-22s %-16s %-10s %-12s %-10d%n",
                    produto.getNome(),
                    produto.getCategoria().getNome(),
                    produto.getUnidade(),
                    moeda.format(produto.getPreco()),
                    produto.getQuantidade()
                );
            }
        }

        pausar();
    }

    private static void menuMovimentacao() {
        int opcao;

        do {
            limparEspacoVisual();
            System.out.println("========== MOVIMENTACAO DE ESTOQUE ==========");
            System.out.println("1 - Registrar entrada");
            System.out.println("2 - Registrar saida");
            System.out.println("3 - Historico de movimentacoes");
            System.out.println("0 - Voltar");
            System.out.println("---------------------------------------------");
            opcao = lerInteiro("Escolha uma opcao: ");

            switch (opcao) {
                case 1:
                    registrarMovimentacao("ENTRADA");
                    break;
                case 2:
                    registrarMovimentacao("SAIDA");
                    break;
                case 3:
                    listarMovimentacoes();
                    break;
                case 0:
                    break;
                default:
                    mensagemErro("Opcao invalida.");
                    pausar();
                    break;
            }
        } while (opcao != 0);
    }

    private static void registrarMovimentacao(String tipo) {
        limparEspacoVisual();
        System.out.println("============ REGISTRAR " + tipo + " ============");

        if (produtos.isEmpty()) {
            mensagemAviso("Nenhum produto cadastrado para movimentar.");
            pausar();
            return;
        }

        String nome = lerTextoObrigatorio("Nome do produto: ");
        Produto produto = buscarProduto(nome);

        if (produto == null) {
            mensagemErro("Produto nao encontrado.");
            pausar();
            return;
        }

        System.out.println("Quantidade atual: " + produto.getQuantidade());
        int quantidade = lerInteiroMinimo("Quantidade da movimentacao: ", 1);

        if (tipo.equals("SAIDA") && quantidade > produto.getQuantidade()) {
            mensagemErro("A quantidade de saida nao pode ser maior que o estoque atual.");
            pausar();
            return;
        }

        LocalDate data = lerData("Data da movimentacao (dd/MM/yyyy): ");
        int quantidadeFinal = tipo.equals("ENTRADA")
            ? produto.getQuantidade() + quantidade
            : produto.getQuantidade() - quantidade;

        System.out.println("\nResumo da movimentacao:");
        System.out.println("Produto: " + produto.getNome());
        System.out.println("Tipo: " + tipo);
        System.out.println("Quantidade movimentada: " + quantidade);
        System.out.println("Quantidade final: " + quantidadeFinal);
        System.out.println("Data: " + data.format(formatoData));

        if (confirmar("Confirmar movimentacao? (S/N): ")) {
            produto.setQuantidade(quantidadeFinal);
            movimentacoes.add(new Movimentacao(produto.getNome(), tipo, quantidade, data));
            mensagemSucesso("Movimentacao registrada com sucesso.");
        } else {
            mensagemAviso("Movimentacao cancelada.");
        }

        pausar();
    }

    private static void listarMovimentacoes() {
        limparEspacoVisual();
        System.out.println("=========== HISTORICO DE MOVIMENTACOES ===========");

        if (movimentacoes.isEmpty()) {
            mensagemAviso("Nenhuma movimentacao registrada.");
        } else {
            System.out.printf("%-14s %-22s %-12s %-10s%n", "Data", "Produto", "Tipo", "Qtd");
            System.out.println("------------------------------------------------------------");

            for (Movimentacao mov : movimentacoes) {
                System.out.printf(
                    "%-14s %-22s %-12s %-10d%n",
                    mov.getData().format(formatoData),
                    mov.getProduto(),
                    mov.getTipo(),
                    mov.getQuantidade()
                );
            }
        }

        pausar();
    }

    private static void menuRelatorios() {
        int opcao;

        do {
            limparEspacoVisual();
            System.out.println("================ RELATORIOS ================");
            System.out.println("1 - Lista de precos");
            System.out.println("2 - Balanco fisico-financeiro");
            System.out.println("3 - Produtos com estoque baixo");
            System.out.println("0 - Voltar");
            System.out.println("--------------------------------------------");
            opcao = lerInteiro("Escolha uma opcao: ");

            switch (opcao) {
                case 1:
                    relatorioListaPrecos();
                    break;
                case 2:
                    relatorioBalancoFisicoFinanceiro();
                    break;
                case 3:
                    relatorioEstoqueBaixo();
                    break;
                case 0:
                    break;
                default:
                    mensagemErro("Opcao invalida.");
                    pausar();
                    break;
            }
        } while (opcao != 0);
    }

    private static void relatorioListaPrecos() {
        limparEspacoVisual();
        System.out.println("============= RELATORIO: LISTA DE PRECOS =============");

        if (produtos.isEmpty()) {
            mensagemAviso("Nenhum produto cadastrado.");
            pausar();
            return;
        }

        ArrayList<Produto> lista = new ArrayList<>(produtos);
        lista.sort(Comparator.comparing(Produto::getNome, String.CASE_INSENSITIVE_ORDER));

        System.out.printf("%-25s %-12s %-15s%n", "Produto", "Unidade", "Preco");
        System.out.println("-------------------------------------------------------");

        for (Produto produto : lista) {
            System.out.printf(
                "%-25s %-12s %-15s%n",
                produto.getNome(),
                produto.getUnidade(),
                moeda.format(produto.getPreco())
            );
        }

        pausar();
    }

    private static void relatorioBalancoFisicoFinanceiro() {
        limparEspacoVisual();
        System.out.println("========= RELATORIO: BALANCO FISICO-FINANCEIRO =========");

        if (produtos.isEmpty()) {
            mensagemAviso("Nenhum produto cadastrado.");
            pausar();
            return;
        }

        ArrayList<Produto> lista = new ArrayList<>(produtos);
        lista.sort(Comparator.comparing(Produto::getNome, String.CASE_INSENSITIVE_ORDER));

        int totalItens = 0;
        double valorTotalEstoque = 0;

        System.out.printf("%-22s %-10s %-16s %-12s %-16s%n", "Produto", "Unidade", "Preco Unit.", "Qtd", "Preco Total");
        System.out.println("----------------------------------------------------------------------------");

        for (Produto produto : lista) {
            double precoTotal = produto.getPreco() * produto.getQuantidade();
            totalItens += produto.getQuantidade();
            valorTotalEstoque += precoTotal;

            System.out.printf(
                "%-22s %-10s %-16s %-12d %-16s%n",
                produto.getNome(),
                produto.getUnidade(),
                moeda.format(produto.getPreco()),
                produto.getQuantidade(),
                moeda.format(precoTotal)
            );
        }

        System.out.println("----------------------------------------------------------------------------");
        System.out.println("Total de itens no estoque: " + totalItens);
        System.out.println("Valor total do estoque: " + moeda.format(valorTotalEstoque));

        pausar();
    }

    private static void relatorioEstoqueBaixo() {
        limparEspacoVisual();
        System.out.println("=========== RELATORIO: ESTOQUE BAIXO ===========");

        if (produtos.isEmpty()) {
            mensagemAviso("Nenhum produto cadastrado.");
            pausar();
            return;
        }

        int limite = lerInteiroMinimo("Mostrar produtos com quantidade menor ou igual a: ", 0);
        boolean encontrou = false;

        System.out.printf("%-25s %-12s %-15s%n", "Produto", "Unidade", "Quantidade");
        System.out.println("-------------------------------------------------------");

        for (Produto produto : produtos) {
            if (produto.getQuantidade() <= limite) {
                encontrou = true;
                System.out.printf(
                    "%-25s %-12s %-15d%n",
                    produto.getNome(),
                    produto.getUnidade(),
                    produto.getQuantidade()
                );
            }
        }

        if (!encontrou) {
            mensagemAviso("Nenhum produto encontrado dentro do limite informado.");
        }

        pausar();
    }

    private static void exibirTestesUsabilidade() {
        limparEspacoVisual();
        System.out.println("============== TESTES DE USABILIDADE ==============");
        System.out.println("[OK] Menu principal possui opcoes claras e numeradas.");
        System.out.println("[OK] O sistema valida campos obrigatorios.");
        System.out.println("[OK] O sistema valida preco maior que zero.");
        System.out.println("[OK] O sistema valida quantidade minima permitida.");
        System.out.println("[OK] Saida de estoque nao permite quantidade maior que o saldo atual.");
        System.out.println("[OK] Relatorios exibem tabelas organizadas.");
        System.out.println("[OK] O usuario consegue retornar ao menu principal.");
        System.out.println("[OK] Mensagens de erro, aviso e sucesso sao exibidas durante o uso.");
        pausar();
    }

    private static Categoria selecionarCategoria() {
        while (true) {
            System.out.println("\nCategorias disponiveis:");
            for (int i = 0; i < categorias.size(); i++) {
                System.out.printf("%d - %s%n", i + 1, categorias.get(i).getNome());
            }

            int opcao = lerInteiro("Escolha a categoria: ");

            if (opcao >= 1 && opcao <= categorias.size()) {
                return categorias.get(opcao - 1);
            }

            mensagemErro("Categoria invalida. Tente novamente.");
        }
    }

    private static Produto buscarProduto(String nome) {
        for (Produto produto : produtos) {
            if (produto.getNome().equalsIgnoreCase(nome)) {
                return produto;
            }
        }
        return null;
    }

    private static Categoria buscarCategoria(String nome) {
        for (Categoria categoria : categorias) {
            if (categoria.getNome().equalsIgnoreCase(nome)) {
                return categoria;
            }
        }
        return null;
    }

    private static void imprimirProduto(Produto produto) {
        System.out.println("--------------------------------------------");
        System.out.println("Nome: " + produto.getNome());
        System.out.println("Categoria: " + produto.getCategoria().getNome());
        System.out.println("Preco: " + moeda.format(produto.getPreco()));
        System.out.println("Unidade: " + produto.getUnidade());
        System.out.println("Quantidade: " + produto.getQuantidade());
        System.out.println("--------------------------------------------");
    }

    private static String lerTextoObrigatorio(String mensagem) {
        String texto;

        do {
            System.out.print(mensagem);
            texto = sc.nextLine().trim();

            if (texto.isEmpty()) {
                mensagemErro("Este campo nao pode ficar vazio.");
            }
        } while (texto.isEmpty());

        return texto;
    }

    private static int lerInteiro(String mensagem) {
        while (true) {
            try {
                System.out.print(mensagem);
                return Integer.parseInt(sc.nextLine().trim());
            } catch (NumberFormatException e) {
                mensagemErro("Digite um numero inteiro valido.");
            }
        }
    }

    private static int lerInteiroMinimo(String mensagem, int minimo) {
        int valor;

        do {
            valor = lerInteiro(mensagem);

            if (valor < minimo) {
                mensagemErro("O valor deve ser maior ou igual a " + minimo + ".");
            }
        } while (valor < minimo);

        return valor;
    }

    private static double lerDoubleMaiorQueZero(String mensagem) {
        while (true) {
            try {
                System.out.print(mensagem);
                double valor = Double.parseDouble(sc.nextLine().replace(",", ".").trim());

                if (valor > 0) {
                    return valor;
                }

                mensagemErro("O valor deve ser maior que zero.");
            } catch (NumberFormatException e) {
                mensagemErro("Digite um valor numerico valido.");
            }
        }
    }

    private static LocalDate lerData(String mensagem) {
        while (true) {
            try {
                System.out.print(mensagem);
                String texto = sc.nextLine().trim();
                return LocalDate.parse(texto, formatoData);
            } catch (DateTimeParseException e) {
                mensagemErro("Data invalida. Use o formato dd/MM/yyyy.");
            }
        }
    }

    private static boolean confirmar(String mensagem) {
        while (true) {
            System.out.print(mensagem);
            String resposta = sc.nextLine().trim();

            if (resposta.equalsIgnoreCase("S")) {
                return true;
            }

            if (resposta.equalsIgnoreCase("N")) {
                return false;
            }

            mensagemErro("Responda apenas com S ou N.");
        }
    }

    private static void pausar() {
        System.out.println("\nPressione ENTER para continuar...");
        sc.nextLine();
    }

    private static void limparEspacoVisual() {
        System.out.println("\n\n");
    }

    private static void mensagemSucesso(String mensagem) {
        System.out.println("[SUCESSO] " + mensagem);
    }

    private static void mensagemErro(String mensagem) {
        System.out.println("[ERRO] " + mensagem);
    }

    private static void mensagemAviso(String mensagem) {
        System.out.println("[AVISO] " + mensagem);
    }

    private static void carregarDadosExemplo() {
        Categoria alimentos = new Categoria("Alimentos");
        Categoria limpeza = new Categoria("Limpeza");

        categorias.add(alimentos);
        categorias.add(limpeza);

        produtos.add(new Produto("Arroz", 24.90, "pct", 15, alimentos));
        produtos.add(new Produto("Feijao", 8.50, "kg", 20, alimentos));
        produtos.add(new Produto("Detergente", 2.99, "un", 30, limpeza));
    }

    private static class Categoria {
        private final String nome;

        public Categoria(String nome) {
            this.nome = nome;
        }

        public String getNome() {
            return nome;
        }
    }

    private static class Produto {
        private final String nome;
        private double preco;
        private final String unidade;
        private int quantidade;
        private final Categoria categoria;

        public Produto(String nome, double preco, String unidade, int quantidade, Categoria categoria) {
            this.nome = nome;
            this.preco = preco;
            this.unidade = unidade;
            this.quantidade = quantidade;
            this.categoria = categoria;
        }

        public String getNome() {
            return nome;
        }

        public double getPreco() {
            return preco;
        }

        public void setPreco(double preco) {
            this.preco = preco;
        }

        public String getUnidade() {
            return unidade;
        }

        public int getQuantidade() {
            return quantidade;
        }

        public void setQuantidade(int quantidade) {
            this.quantidade = quantidade;
        }

        public Categoria getCategoria() {
            return categoria;
        }
    }

    private static class Movimentacao {
        private final String produto;
        private final String tipo;
        private final int quantidade;
        private final LocalDate data;

        public Movimentacao(String produto, String tipo, int quantidade, LocalDate data) {
            this.produto = produto;
            this.tipo = tipo;
            this.quantidade = quantidade;
            this.data = data;
        }

        public String getProduto() {
            return produto;
        }

        public String getTipo() {
            return tipo;
        }

        public int getQuantidade() {
            return quantidade;
        }

        public LocalDate getData() {
            return data;
        }
    }
}
