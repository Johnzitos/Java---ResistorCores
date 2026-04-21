package resistorcores;

import java.util.Scanner;

public class ResistorCores {

    public static void main(String[] args) {
        Scanner leitor = new Scanner(System.in);

        System.out.println("Digite as cores separadas por hifen (ex: marrom-verde):");
        String entrada = leitor.nextLine();

        String[] cores = entrada.split("-");

        if (cores.length >= 2) {
            int dezena = corParaNumero(cores[0]);
            int unidade = corParaNumero(cores[1]);

            int valorFinal = (dezena * 10) + unidade;

            if (dezena != -1 && unidade != -1) {
                System.out.println(valorFinal);
            }
        } else {
            System.out.println("Por favor, insira pelo menos duas cores separadas por '-'.");
        }

    }

    public static int corParaNumero(String cor) {
        String corLimpa = cor.toLowerCase();

        if (corLimpa.equals("preto")) {
            return 0;
        } else if (corLimpa.equals("marrom")) {
            return 1;
        } else if (corLimpa.equals("vermelho")) {
            return 2;
        } else if (corLimpa.equals("laranja")) {
            return 3;
        } else if (corLimpa.equals("amarelo")) {
            return 4;
        } else if (corLimpa.equals("verde")) {
            return 5;
        } else if (corLimpa.equals("azul")) {
            return 6;
        } else if (corLimpa.equals("violeta")) {
            return 7;
        } else if (corLimpa.equals("cinza")) {
            return 8;
        } else if (corLimpa.equals("branco")) {
            return 9;
        }
        return -1;
    }
}
