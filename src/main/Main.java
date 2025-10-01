package main;

import modelo.Financiamento;
import util.Arquivos;
import util.InterfaceUsuario;
import modelo.Casa;
import modelo.Terreno;
import modelo.Apartamento;

import java.util.ArrayList;
import java.util.List;

import static util.InterfaceUsuario.pedirPrazoFinanciamento;


public class Main {
    public static void main(String[] args) {
        InterfaceUsuario interfaceUsuario = new InterfaceUsuario();
        List<Financiamento> listaDeFinanciamento = new ArrayList<>();

        try {
            System.out.println("---Solicitação de dados do TERRENO---");
            double TaxaJuros = interfaceUsuario.pedirTaxaJuros();
            int prazoFinanciamento = pedirPrazoFinanciamento();
            double valorImovel = InterfaceUsuario.pedirValorImovel();
            String tipoZona = InterfaceUsuario.pedirTipoZona();


            Financiamento financiamentoUsuario = new Terreno(valorImovel, prazoFinanciamento, TaxaJuros, tipoZona);
            listaDeFinanciamento.add(financiamentoUsuario);

        } catch (Exception e) {
            System.out.println("Erro ao cadastrar o financiamento do terreno: " + e.getMessage());
        }

        try {
            System.out.println("---Solicitação de dados da CASA---");
            double TaxaJuros = interfaceUsuario.pedirTaxaJuros();
            int prazoFinanciamento = pedirPrazoFinanciamento();
            double valorImovel = InterfaceUsuario.pedirValorImovel();
            double areaConstruida = InterfaceUsuario.pedirAreaConstruida();
            double areaTerreno = InterfaceUsuario.pedirAreaTerreno();


            Financiamento financiamentoUsuario = new Casa(valorImovel, prazoFinanciamento, TaxaJuros, areaConstruida, areaTerreno);
            listaDeFinanciamento.add(financiamentoUsuario);
        } catch (Exception e) {
            System.out.println("Erro ao cadastrar o financiamento da casa" + e.getMessage());
        }

        try {
            System.out.println("---Solicitação de dados do APARTAMENTO---");
            double TaxaJuros = interfaceUsuario.pedirTaxaJuros();
            int prazoFinanciamento = pedirPrazoFinanciamento();
            double valorImovel = InterfaceUsuario.pedirValorImovel();
            int vagaGaragem = InterfaceUsuario.pedirVagaGarem();
            int andar = InterfaceUsuario.pedirAndar();

            Financiamento financiamentoUsuario = new Apartamento(valorImovel, prazoFinanciamento, TaxaJuros, vagaGaragem, andar);
            listaDeFinanciamento.add(financiamentoUsuario);
        } catch (Exception e) {
            System.out.println("Erro ao cadastrar o financiamento do apartamento" + e.getMessage());
        }

        Arquivos.SalvarDados(listaDeFinanciamento);
        Arquivos.LerDados();


        Arquivos.SalvarDados(listaDeFinanciamento);
        List<Financiamento> listaLida = Arquivos.lerObjeto();
        if (listaLida != null) {
            System.out.println("Arquivos Lidos do arquivo serializado");
            for(Financiamento f : listaLida) {
                System.out.println(f.toString());
            }
        }
    }
}
