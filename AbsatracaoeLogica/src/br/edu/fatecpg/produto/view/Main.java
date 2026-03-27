package br.edu.fatecpg.produto.view;
import br.edu.fatecpg.produto.model.Produto;
public class Main {

	    public static void main(String[] args) {

	        Produto p = new Produto("Cadeira", 150.0, 10);

	        p.exibirDados();

	        System.out.println("\nEntrada de 5 unidades...");
	        p.entrada(5);

	        p.exibirDados();

	        System.out.println("\nSaída de 8 unidades...");
	        p.saida(8);

	        p.exibirDados();

	        System.out.println("\nTentando retirar 20...");
	        p.saida(20); 

	        p.exibirDados();
	    }
	}
