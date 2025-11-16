package br.com.lanche;

public class QuadradoParaCirculo implements  FormaGeometrica{
    private final Quadrado quadrado;

    public QuadradoParaCirculo(Quadrado quadrado) {
        this.quadrado = quadrado;
    }

    @Override
    public double calcularArea() {

        double raioAdaptado = quadrado.getLado() / 2;
        return Math.PI * raioAdaptado * raioAdaptado;
    }
}
