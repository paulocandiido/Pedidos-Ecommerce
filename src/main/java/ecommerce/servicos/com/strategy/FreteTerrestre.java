package ecommerce.servicos.com.strategy;

public class FreteTerrestre implements FreteStrategy {

    public double calcular(double valor) {
        return valor * 0.05;
    }
}
