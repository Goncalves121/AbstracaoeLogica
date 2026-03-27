package br.edu.fatecpg.Carro.model;

public class Carro {

    private String marca;
    private double consumo;
    private double combustivel;


    public Carro(String marca, double consumo, double combustivel) {
        this.marca = marca;
        this.consumo = consumo;
        this.combustivel = combustivel;
    }


    public void viajar(double distancia) {
        double necessario = distancia / consumo;

        if (necessario <= combustivel) {
            combustivel -= necessario;
            System.out.println("Viagem realizada com sucesso!");
        } else {
            System.out.println("Combustível insuficiente!");
        }
    }


    public void abastecer(double litros) {
        if (litros > 0) {
            combustivel += litros;
        }
    }


    public double calcularAutonomia() {
        return combustivel * consumo;
   }

 
    public void exibirDados() {
        System.out.println("Marca: " + marca);
        System.out.printf("Combustível: %.2f litros%n", combustivel);
        System.out.printf("Autonomia: %.2f km%n", calcularAutonomia());
    }
}
