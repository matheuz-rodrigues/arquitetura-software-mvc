package view;

import java.util.List;
import java.util.Scanner;

/**
 * VIEW: responsável por apresentar as informações ao usuário
 * e ler o que ele digita. Não guarda dados nem toma decisões.
 */
public class SistemaView {
    private final Scanner scanner = new Scanner(System.in);

    public int mostrarMenu() {
        System.out.println();
        System.out.println("===== MENU =====");
        System.out.println("1 - Adicionar usuario");
        System.out.println("2 - Remover usuario");
        System.out.println("3 - Adicionar produto");
        System.out.println("4 - Remover produto");
        System.out.println("5 - Listar tudo");
        System.out.println("0 - Sair");
        return lerInteiro("Opcao: ");
    }

    public String lerTexto(String rotulo) {
        System.out.print(rotulo);
        return scanner.nextLine().trim();
    }

    public int lerInteiro(String rotulo) {
        while (true) {
            try {
                return Integer.parseInt(lerTexto(rotulo));
            } catch (NumberFormatException e) {
                System.out.println("Digite um numero inteiro.");
            }
        }
    }

    public double lerDecimal(String rotulo) {
        while (true) {
            try {
                return Double.parseDouble(lerTexto(rotulo).replace(',', '.'));
            } catch (NumberFormatException e) {
                System.out.println("Digite um numero (ex: 10,50).");
            }
        }
    }

    public void mostrarLista(String titulo, List<?> itens) {
        System.out.println("--- " + titulo + " ---");
        if (itens.isEmpty()) {
            System.out.println("(vazio)");
        }
        for (Object item : itens) {
            System.out.println(item);
        }
    }

    public void mostrarMensagem(String msg) {
        System.out.println(">> " + msg);
    }
}
