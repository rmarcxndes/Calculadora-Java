package modelo;

import util.AumentoMaiorDoQueJurosException;

public class Casa extends Financiamento {

    protected double areaConstruida;
    protected double areaTerreno;

    public Casa(double valorImovel, int prazoFinanciamento, double taxaJurosAnual, double areaConstruida, double areaTerreno) {
        super(valorImovel, prazoFinanciamento, taxaJurosAnual);
        this.areaConstruida = areaConstruida;
        this.areaTerreno = areaTerreno;
    }

    private void validarAumentoMaiorDoQueJuros(double valorJuros, double valorAumento) throws AumentoMaiorDoQueJurosException {
        double metadeJuros = valorJuros / 2;
        if (valorAumento > metadeJuros) {
            throw new AumentoMaiorDoQueJurosException(
                    "Acréscimo de R$ " + valorAumento + " é maior do que a metade dos juros (R$ " + metadeJuros + ")!"
            );
        }
    }

    public double calcularPagamentoMensal() {
        double parcelaBase = (valorImovel / (prazoFinanciamento * 12));
        double valorJuros = parcelaBase * (taxaJurosAnual / 12 / 100);
        double valorAumento = 80;
        double valorFinal = parcelaBase + valorJuros;

        try {
            validarAumentoMaiorDoQueJuros(valorJuros, valorAumento);
        } catch (AumentoMaiorDoQueJurosException e){
            valorAumento = valorJuros / 2;
        }


        return valorFinal + valorAumento;
    }

    public double calcularTotalPagamento() {
        return calcularPagamentoMensal() * prazoFinanciamento * 12;
    }

    public void mostrarDadosFinanciamento() {
        System.out.println("Financiamento de Casa");
        super.mostrarDadosFinanciamento();
        System.out.println("Inclui taxa fixa de R$ 80 por parcela referente ao seguro obrigatório.");
        System.out.println("Valor total com seguro: R$ " + calcularTotalPagamento());
    }

    public String toString() {
        return "Casa | Valor do Imovel: " + getvalorImovel() + " | Total Pagamento: " + calcularTotalPagamento() + " | Pagamento Mensal: " + calcularPagamentoMensal() + " | Taxa de Juros Anual: " + gettaxaJurosAnual() + " | Prazo Financiamento: " + getprazoFinanciamento() + " | Area Construída: " + areaConstruida + "m² | Area do Tereno: " + areaTerreno + "m²";

    }
}
