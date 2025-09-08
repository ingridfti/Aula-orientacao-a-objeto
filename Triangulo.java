package entities;

public class Triangulo {
    public double a;
    public double b;
    public double c;

    // esse metodo n precisa de parametros, pois tudo oq é necessario p/ calcular a area,
    // ja esta na classe Triangulo (atributos a, b e c)
    public double area() {
        double p = (a + b + c) / 2;
        return Math.sqrt(p * (p - a) * (p - b) * (p - c));
    }
}
