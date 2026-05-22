package br.com.gerenciador.util;

import java.util.Scanner;

public final class InputUtil {
    private InputUtil() {}

    public static String lerTextoObrigatorio(Scanner scanner, String mensagem) {
        while (true) {
            System.out.print(mensagem);
            String valor = scanner.nextLine().trim();
            if (!valor.isBlank()) return valor;
            System.out.println("Campo obrigatório. Tente novamente.");
        }
    }

    public static String lerTelefone(Scanner scanner, String mensagem) {
        while (true) {
            String telefone = lerTextoObrigatorio(scanner, mensagem);
            if (telefone.length() < 12) return telefone;
            System.out.println("Telefone inválido. São 11 digitos (só os numeros)");
        }
    }
    public static String lerStatus(Scanner scanner, String mensagem) {
        System.out.print(mensagem);
        while (true) {
            int opcao = Integer.parseInt(scanner.nextLine().trim());
            switch (opcao) {
                case 1: return "PENDENTE";
                case 2: return "PAGO";
                case 3: return "CANCELADO";
            }
            System.out.println("opção inválida. ");
        }
    }

    public static int lerInteiro(Scanner scanner, String mensagem) {
        while (true) {
            System.out.print(mensagem);
            try {
                return Integer.parseInt(scanner.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Digite um número inteiro válido.");
            }
        }
    }

    public static double lerDecimalPositivo(Scanner scanner, String mensagem) {
        while (true) {
            System.out.print(mensagem);
            try {
                String valorDigitado = scanner.nextLine().replaceAll(",",".");
                double valor = Double.parseDouble(valorDigitado);
                if (valor > 0.0) return valor;
                System.out.println("O valor precisa ser maior que zero.");
            } catch (NumberFormatException e) {
                System.out.println("Digite um valor válido. Exemplo: 99.90");
            }
        }
    }
}
