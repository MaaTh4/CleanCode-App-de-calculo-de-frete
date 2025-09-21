package org.example.frete;

import org.example.dominio.Entrega;

public class FreteEconomico implements CalculadoraFrete {

    private static final double MULTIPLICADOR = 1.1;
    private static final double DESCONTO = 5.0;

    @Override
    public double calcular(Entrega entrega) {
        double valor = entrega.getPeso() * MULTIPLICADOR;
        return Math.max(0, valor - DESCONTO);
    }
}