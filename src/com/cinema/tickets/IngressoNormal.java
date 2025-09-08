package com.cinema.tickets;

public class IngressoNormal extends Ingresso {
    public IngressoNormal(double valor, String nomeFilme, boolean isDublado) {
        super(valor, nomeFilme, isDublado);
    }

    @Override
    public double getValorReal() {
        return valor;
    }

    @Override
    public String toString() {
        return "Ingresso Normal - " + super.toString() +
                String.format(" | Valor Final: R$ %.2f", getValorReal());
    }
}
