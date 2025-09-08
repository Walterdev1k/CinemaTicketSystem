package com.cinema.tickets;

public abstract class Ingresso {
    protected double valor;
    protected String nomeFilme;
    protected boolean isDublado;

    public Ingresso(double valor, String nomeFilme, boolean isDublado) {
        this.valor = valor;
        this.nomeFilme = nomeFilme;
        this.isDublado = isDublado;
    }

    public abstract double getValorReal();

    public String getTipoAudio() {
        return isDublado ? "Dublado" : "Legendado";
    }

    @Override
    public String toString() {
        return String.format("Filme: %s | %s | Valor Base: R$ %.2f",
                nomeFilme, getTipoAudio(), valor);
    }

    // Getters
    public double getValor() { return valor; }
    public String getNomeFilme() { return nomeFilme; }
    public boolean isDublado() { return isDublado; }
}
