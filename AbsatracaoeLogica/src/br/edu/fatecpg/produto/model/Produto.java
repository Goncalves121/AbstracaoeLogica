package br.edu.fatecpg.produto.model;

public class Produto {

    private String nome;
    private double preco;
    private int quantidade;

    // Construtor
    public Produto(String nome, double preco, int quantidade) {
        this.nome = nome;
        this.preco = preco;
        this.quantidade = quantidade;
    }

    // Calcular valor total em estoque
    public double calcularValorTotal() {
        return preco * quantidade;
    }

    // Entrada de produtos (aumenta estoque)
    public void entrada(int qtd) {
        quantidade += qtd;
    }

    // Saída de produtos (diminui estoque)
    public void saida(int qtd) {
        if (qtd <= quantidade) {
            quantidade -= qtd;
        } else {
            System.out.println("Estoque insuficiente!");
        }
    }

    // Exibir dados
    public void exibirDados() {
        System.out.println("Produto: " + nome);
        System.out.println("Preço: " + preco);
        System.out.println("Quantidade: " + quantidade);
        System.out.println("Valor total em estoque: " + calcularValorTotal());
    }
}
