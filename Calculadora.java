import java.util.*;

public class Calculadora {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        boolean continuar = true;

        while (continuar) {
            System.out.println("\nBem vindo a Calculadora!");
            System.out.println("Escolha uma operacao:");
            System.out.println("1 - Soma");
            System.out.println("2 - Subtracao");
            System.out.println("3 - Multiplicacao");
            System.out.println("4 - Divisao");
            System.out.println("0 - Sair");

            int operacao = sc.nextInt();

            if (operacao == 0) {
                System.out.println("Encerrando a calculadora.");
                continuar = false;
                continue;
            }

            System.out.println("Digite o primeiro numero:");
            double num1 = sc.nextDouble();
            System.out.println("Digite o segundo numero:");
            double num2 = sc.nextDouble();

            double resultado = 0;
            switch (operacao) {
                case 1:
                    resultado = num1 + num2;
                    break;
                case 2:
                    resultado = num1 - num2;
                    break;
                case 3:
                    resultado = num1 * num2;
                    break;
                case 4:
                    if (num2 != 0) {
                        resultado = num1 / num2;
                    } else {
                        System.out.println("Erro: Divisao por zero nao permitida.");
                    }
                    break;
                default:
                    System.out.println("Operacao invalida.");
                    continue;
            }

            System.out.println("O resultado da operacao eh: " + resultado);
        }

        sc.close();
    }
}
