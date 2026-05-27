/**
 * Classe que representa um produto no estoque comercial.
 */
public class Produto {
    private String nome;
    private double preco;
    private String unidade; // exemplo: "kg", "litro"
    private int quantidadeEstoque;

    /**
     * Construtor para criar um novo produto.
     * @param nome
     * @param preco
     * @param unidade
     * @param quantidadeEstoque
     */
    public Produto(String nome, double preco, String unidade, int quantidadeEstoque) {
        this.nome = nome;
        this.preco = preco;
        this.unidade = unidade;
        this.quantidadeEstoque = quantidadeEstoque;
    }

    Produto(String arroz, double d) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    /**
     * Getters e Setters para os atributos do produto.
     */
    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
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

    public void setUnidade(String unidade) {
        this.unidade = unidade;
    }

    public int getQuantidadeEstoque() {
        return quantidadeEstoque;
    }

    public void setQuantidadeEstoque(int quantidadeEstoque) {
        this.quantidadeEstoque = quantidadeEstoque;
    }
}