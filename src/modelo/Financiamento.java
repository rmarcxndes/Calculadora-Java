package modelo;

import java.io.Serializable;

public abstract class Financiamento implements Serializable {
    private static final long serialVersionUID = 1L;


    // Atributos
    protected double valorImovel;
    protected int prazoFinanciamento;
    protected double taxaJurosAnual;

    // Construtor
    public Financiamento(double valorDesejavelImovel, int prazoFinanciamento, double taxaJurosAnual) {
        this.valorImovel = valorDesejavelImovel;
        this.prazoFinanciamento = prazoFinanciamento;
        this.taxaJurosAnual = taxaJurosAnual;
    }

    // getter
    public double getvalorImovel() {
        return this.valorImovel;
    }

    public int getprazoFinanciamento() {

        return this.prazoFinanciamento;
    }

    public double gettaxaJurosAnual() {

        return this.taxaJurosAnual;
    }

    // Metódos
    public abstract double calcularPagamentoMensal();
    public abstract double calcularTotalPagamento();

    public void mostrarDadosFinanciamento() {
        double valorTotalFinanciamento = valorImovel * Math.pow(1 + (taxaJurosAnual / 100), prazoFinanciamento);

        System.out.println("Dados do Financiamento ");
        System.out.println("Valor do imóvel = R$ " + valorImovel);
        System.out.println("Prazo do financiamento: " + prazoFinanciamento);
        System.out.println("Taxa de juros anual: " + taxaJurosAnual);
        System.out.println("Valor a ser pago no final = R$ " + valorTotalFinanciamento);
    }

}





