package ecommerce.servicos.com.strategy;

public class FreteAereo implements FreteStrategy {

    public double calcular(double valor) {
        return valor * 0.10;
    }
}