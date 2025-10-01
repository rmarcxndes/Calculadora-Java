package modelo;

public class Terreno extends Financiamento {
    protected String tipoZona;
    public Terreno(double valorImovel, int prazoFinanciamento, double taxaJurosAnual, String tipoZona) {
        super(valorImovel, prazoFinanciamento, taxaJurosAnual);
        this.tipoZona = tipoZona;
    }

    public double calcularPagamentoMensal() {
        double base = (valorImovel / (prazoFinanciamento * 12)) * (1 + (taxaJurosAnual / 12 / 100));
        return base * 1.02;
    }

    public double calcularTotalPagamento() {
        return calcularPagamentoMensal() * prazoFinanciamento * 12;
    }

    public void mostrarDadosFinanciamento() {
            double parcela = calcularPagamentoMensal();
            double total = parcela * prazoFinanciamento * 12;


        System.out.println("Financiamento de Terreno");
        System.out.println("Valor do imóvel: R$ " + valorImovel);
        System.out.println("Prazo: " + prazoFinanciamento + " anos");
        System.out.println("Taxa de juros anual: " + taxaJurosAnual + "%");
        System.out.printf("Parcela mensal com acréscimo: R$ %.2f\n", parcela);
        System.out.printf("Total a pagar ao final: R$ %.2f\n", total);
    }

    public String toString() {
        return "Terreno | Valor do Imovel: " + getvalorImovel() + " | Total Pagamento: " + calcularTotalPagamento() + " | Pagamento Mensal: " + calcularPagamentoMensal() + " | Taxa de Juros Anual: " + gettaxaJurosAnual() + " | Prazo de Financiamento" + getprazoFinanciamento() + " | Tipo de Zona: " + tipoZona;
    }
}