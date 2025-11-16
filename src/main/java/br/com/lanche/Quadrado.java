package br.com.lanche;

public class Quadrado {
    private final double lado;

    public Quadrado(double lado) {
        this.lado = lado;
    }

    public double calcularArea() {
        return lado * lado;
    }

    public double getLado() {
        return lado;
    }
}
