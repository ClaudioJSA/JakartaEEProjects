package br.edu.ifnmg.aluno.cjsa.claudioalcantaraapp1.resources;

public class Imc {
    public static String calcular(double peso, double altura) {
        if (altura <= 0) return "Altura inválida.";
        double imc = peso / (altura * altura);
        if (imc < 18.5) return "IMC: " + imc + " (Abaixo do peso)";
        else if (imc < 25) return "IMC: " + imc + " (Peso normal)";
        else if (imc < 30) return "IMC: " + imc + " (Sobrepeso)";
        else return "IMC: " + imc + " (Obesidade)";
    }
}
