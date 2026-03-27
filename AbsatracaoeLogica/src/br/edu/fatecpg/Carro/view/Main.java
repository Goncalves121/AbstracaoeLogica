package br.edu.fatecpg.Carro.view;
import br.edu.fatecpg.Carro.model.Carro;
public class Main {

    public static void main(String[] args) {

        Carro c = new Carro("BYD", 12.0, 20.0);

        c.exibirDados();

        System.out.println("\nViajando 100 km...");
        c.viajar(100);

        c.exibirDados();

        System.out.println("\nAbastecendo 10 litros...");
        c.abastecer(10);

        c.exibirDados();
    }
}

	