package br.edu.fatecpg.retangulo.view;
import br.edu.fatecpg.retangulo.model.Retangulo;
public class Main {

    public static void main(String[] args) {

        Retangulo tampo = new Retangulo(2.0, 1.5);

        System.out.println("Área: " + tampo.calcularArea());
        System.out.println("Perímetro: " + tampo.calcularPerimetro());
    }
}