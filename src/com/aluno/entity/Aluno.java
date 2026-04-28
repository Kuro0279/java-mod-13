package com.aluno.entity;

public class Aluno {
    private String nome;
    private int[] notas;

    public Aluno(String nome, int quantidadeNotas) {
        this.nome = nome;
        this.notas = new int[quantidadeNotas];
    }

    public String getNome() {
        return nome;
    }

    public int[] getNotas() {
        return notas;
    }

    public void setNota(int indice, int nota) {
        this.notas[indice] = nota;
    }

    public double calcularMedia() {
        double soma = 0;
        for (double nota : notas) {
            soma+= nota;
        }
        return soma/notas.length;
    }

    public void exibirDados() {
        System.out.println("Aluno: " + nome);
        System.out.println("Notas: ");
        for (double nota : notas) {
            System.out.println(nota + " ");
        }
        System.out.println("\nMédia: " + calcularMedia() +"\n");
    }
}


