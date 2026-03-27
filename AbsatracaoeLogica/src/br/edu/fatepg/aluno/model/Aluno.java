package br.edu.fatepg.aluno.model;

public class Aluno {
	public String nome;
	public double nota1;
	public double nota2;
	public double nota3;
	
	 public Aluno(String nome, double nota1, double nota2, double nota3) {
	        this.nome = nome;
	        this.nota1 = nota1;
	        this.nota2 = nota2;
	        this.nota3 = nota3;
	    }
	 public double calcularMedia() {
		 return (nota1 + nota2 + nota3) / 3;
	 }
	 
	 public boolean aprovado() {
		 return calcularMedia()>= 7.0;
	 }
	 

	public void exibirResultado() {
		 System.out.println("Aluno: "+ nome);
		 System.out.println("Média: " + String.format("%.2f", calcularMedia()));
		 
		 if(aprovado()) {
			 System.out.println("Aprovado");
		 }else {
			 System.out.println("Reprovado");
		 }
	 }
	
}
