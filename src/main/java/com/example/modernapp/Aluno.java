package com.example.modernapp;

import java.util.UUID;

public class Aluno {
    private String id;
    private String nome;
    private double[] notas;

    public Aluno(String nome, double[] notas) {
        this.id = UUID.randomUUID().toString();
        this.nome = nome;
        this.notas = notas;
    }

    public String getId() {
        return id;
    }

    public String getNome() {
        return nome;
    }

    public double[] getNotas() {
        return notas;
    }

    public void setNotas(double[] notas) {
        this.notas = notas;
    }

    public double calcularMedia() {
        double soma = 0;
        for (double nota : notas) {
            soma += nota;
        }
        return soma / notas.length;
    }
}
