package br.edu.fatecpg.funcionario.view;
import br.edu.fatecpg.funcionario.model.Funcionario;
public class Main {

    public static void main(String[] args) {

        Funcionario f = new Funcionario("João", 2000.0);

        f.exibirDados();

        System.out.println("\nAplicando aumento de 10%...\n");
        f.aplicarAumento(10);

        f.exibirDados();
    }
}
