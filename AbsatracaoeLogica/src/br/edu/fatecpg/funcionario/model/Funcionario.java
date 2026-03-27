package br.edu.fatecpg.funcionario.model;

public class Funcionario {
	private String nome;
	private double salario;
	
	public Funcionario(String nome, double salario) {
		this.nome = nome;
		this.salario = salario;
	}
	
	public void aplicarAumento(double percentual) {
		salario += salario * (percentual / 100);
	}
	public double calcularSalarioAnual() {
		return salario * 12;
	}
	
	public void exibirDados() {
		System.out.println("nome: " + nome);
		System.out.println("salário mensal: " + salario);
		System.out.println("salário anual0: " + calcularSalarioAnual());
		
	}
}
