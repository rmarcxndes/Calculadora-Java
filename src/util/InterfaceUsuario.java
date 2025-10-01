package util;

import java.util.Scanner;
import java.util.InputMismatchException;

public class InterfaceUsuario {
    static Scanner scanner = new Scanner(System.in);

    // Métodos
    public static double pedirValorImovel() {
        double valor = 0;
        boolean entradaValida = false;
        do {
            System.out.print("Digite o valor do imóvel: ");
            try {
                valor = scanner.nextDouble();
                if (valor <= 0) {
                    System.out.println("Valor inválido. Digite um número maior que zero");
                } else {
                    entradaValida = true;
                }
            } catch (InputMismatchException e) {
                System.out.println("Entrada inválida. Digite apenas números");
                scanner.nextLine();
            }
        } while (!entradaValida);
        return valor;
    }


    public static int pedirPrazoFinanciamento() {
        int prazo = 0;
        boolean entradaValida2 = false;

        do {
            System.out.print("Digite o prazo do financiamento em anos: ");
            try {
                prazo = scanner.nextInt();
                if (prazo <= 0 || prazo > 40) {
                    System.out.println("Valor inválido. Tente novamente");
                } else {
                    entradaValida2 = true;
                }
            } catch (InputMismatchException e) {
                System.out.println("Entrada inválida. Digite apenas números inteiros.");
                scanner.nextLine();
            }

        } while (!entradaValida2);

        return prazo;
    }


    public static double pedirTaxaJuros() {
        double taxa = 0;
        boolean entradaValida3 = false;
        do {
            System.out.print("Digite a taxa de juros anual: ");
            try {
            taxa = scanner.nextDouble();
            if (taxa <= 0 || taxa > 20) {
                System.out.println("Valor inválido. Tente novamente");
            } else {
                entradaValida3 = true;
            }
            } catch (InputMismatchException e) {
                    System.out.println("entrada inválida. Digite um valor válido");
                    scanner.nextLine();
            }
        } while (!entradaValida3);
        return taxa;
    }

    public static double pedirAreaConstruida() {
        System.out.print("Digite a área construída (em m²): ");
        return scanner.nextDouble();
    }

    public static double pedirAreaTerreno() {
        System.out.print("Digite a área do terreno (em m²): ");
        return scanner.nextDouble();
    }

    public static int pedirVagaGarem() {
        System.out.println("Digite o número de vagas de garagem: ");
        return scanner.nextInt();
    }

    public static int pedirAndar() {
        System.out.println("Digite o número do andar: ");
        return scanner.nextInt();
    }

    public static String pedirTipoZona() {
        System.out.println("Digite o tipo da zona: ");
        return scanner.next();
    }
}
