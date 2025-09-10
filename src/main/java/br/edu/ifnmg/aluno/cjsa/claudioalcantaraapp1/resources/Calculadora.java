package br.edu.ifnmg.aluno.cjsa.claudioalcantaraapp1.resources;

public class Calculadora {
    private double a, b;

    public Calculadora(double a, double b) {
        this.a = a;
        this.b = b;
    }

    public double soma() { return a + b; }
    public double subtracao() { return a - b; }
    public double multiplicacao() { return a * b; }
    public Double divisao() { 
        if (b == 0) return null;
        return a / b;
    }
}
