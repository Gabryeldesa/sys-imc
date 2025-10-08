package org.sysimc.Model;


public class Pessoa {


    private String nome;
    private double altura; // em metros
    private double peso;   // em kg
    private double imc;

    public Pessoa(String nome, double altura, double peso) {
        this.nome = nome;
        this.altura = altura;
        this.peso = peso;
        this.imc = calcularIMC();
    }


    public double calcularIMC() {
        if (this.altura <= 0) {
            return 0.0;
        }
        return this.peso / (this.altura * this.altura);
    }

    public String getClassificacao() {
        double imc = this.imc;
        if (imc < 18.5) {
            return "Abaixo do Peso: IMC < 18.5";
        } else if (imc < 25) {
            // Faixa: 18.5 <= IMC < 25
            return "Peso Normal:";
        } else if (imc < 30) {
            return "Sobrepeso:";
        } else if (imc < 35) {
            return "Obesidade Grau 1:";
        } else if (imc < 40) {
            return "Obesidade Grau 2:";
        } else {
            return "Obesidade Grau 3:";
        }
    }


        public String getNome() {
            return nome;
        }

        public double getAltura() {
            return altura;
        }

        public double getPeso() {
            return peso;
        }

        public double getImc() {
            return imc;
        }
}
