package app.formas;

public class Triangulo {
    public double a;
    public double b;
    public double c;
    
    public double Area(){
        double p = (a + b + c) / 2.0;
        double result = Math.sqrt(p * (p - a) * (p - b) * (p - c));
        return result;
    }
}
