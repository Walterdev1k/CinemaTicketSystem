package com.cinema.tickets;

public class IngressoFamilia extends Ingresso {
    private int numeroPessoas;

    public IngressoFamilia(double valor, String nomeFilme, boolean isDublado, int numeroPessoas) {
        super(valor, nomeFilme, isDublado);
        this.numeroPessoas = numeroPessoas;
    }

    @Override
    public double getValorReal() {
        double valorTotal = valor * numeroPessoas;
        if (numeroPessoas > 3) {
            valorTotal *= 0.95; // 5% de desconto
        }
        return valorTotal;
    }

    public int getNumeroPessoas() {
        return numeroPessoas;
    }

    @Override
    public String toString() {
        return "Ingresso Família - " + super.toString() +
                String.format(" | Pessoas: %d | Valor Final: R$ %.2f",
                        numeroPessoas, getValorReal());
    }
}
