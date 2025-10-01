package modelo;

public class Apartamento extends Financiamento {
    protected int vagaGaragem;
    protected int andar;

    public Apartamento(double valorImovel, int prazoFinanciamento, double taxaJurosAnual, int vagaGaragem, int andar) {
        super(valorImovel, prazoFinanciamento, taxaJurosAnual);
        this.vagaGaragem = vagaGaragem;
        this.andar = andar;
    }

    public double calcularPagamentoMensal() {
        int meses = prazoFinanciamento * 12;
        double taxaMensal = (taxaJurosAnual/12) / 100;
        double p = valorImovel;

        // Fórmula PRICE:
        double parcela = p * (taxaMensal / (1 - Math.pow(1 + taxaMensal, 12)));
        return parcela;
    }

    @Override
    public double calcularTotalPagamento() {
        return calcularPagamentoMensal() * prazoFinanciamento * 12;
    }

    public void mostrarDadosFinanciamento() {
        System.out.println("Financiamento de Apartamento");
        super.mostrarDadosFinanciamento();
        System.out.println("Sistema de amortização: PRICE");
        System.out.printf("Parcela mensal: R$ %.2f\n", calcularPagamentoMensal());
        System.out.printf("Total a pagar ao final: R$ %.2f\n", calcularTotalPagamento());
    }

    public String toString() {
        return "Apartamento | Valor do Imovel: " + getvalorImovel() + " | Total Pagamento: " + calcularTotalPagamento() + " | Pagamento Mensal: " + calcularPagamentoMensal() + " | Taxa de Juros Anual: " + gettaxaJurosAnual() + " | Prazo de Financiamento" + getprazoFinanciamento() + " | Quantidade de Vagas: " + vagaGaragem + " | Andar: " + andar;
    }
}

