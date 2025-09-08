package com.cinema.tickets;

public class MeiaEntrada extends Ingresso {
    public MeiaEntrada(double valor, String nomeFilme, boolean isDublado) {
        super(valor, nomeFilme, isDublado);
    }

    @Override
    public double getValorReal() {
        return valor / 2;
    }

    @Override
    public String toString() {
        return "Meia Entrada - " + super.toString() +
                String.format(" | Valor Final: R$ %.2f", getValorReal());
    }
}
