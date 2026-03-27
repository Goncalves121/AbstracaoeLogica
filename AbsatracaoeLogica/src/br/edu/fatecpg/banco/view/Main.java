package br.edu.fatecpg.banco.view;
import br.edu.fatecpg.banco.model.ContaBancaria;
public class Main {

    public static void main(String[] args) {

        ContaBancaria conta = new ContaBancaria("Maria", 1000.0);

        conta.exibirSaldo();

        System.out.println("\nDepositando 900...");
        conta.depositar(900);

        conta.exibirSaldo();

        System.out.println("\nSacando 300...");
        conta.sacar(300);

        conta.exibirSaldo();

        System.out.println("\nTentando sacar 2000...");
        conta.sacar(2000);

        conta.exibirSaldo();
    }
}
