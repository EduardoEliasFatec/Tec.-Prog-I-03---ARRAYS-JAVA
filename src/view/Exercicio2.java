package view;

import java.util.Scanner;

public class Exercicio2 {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        int[] numeros = new int[10];
        int i, qtdPares = 0, qtdImpares = 0;

        for (i = 0; i < 10; i++) {

            System.out.println("Digite um número: ");
            numeros[i] = scanner.nextInt();

        }

        for (i = 0; i < 10; i++) {

            if (numeros[i] % 2 == 0) {
                qtdPares++;
            } else {
                qtdImpares++;
            }

        }

        System.out.println("Quantidade de números pares: " + qtdPares);
        System.out.println("Números pares:");

        for (i = 0; i < 10; i++) {

            if (numeros[i] % 2 == 0) {
                System.out.println(numeros[i]);
            }

        }

        System.out.println("Quantidade de números ímpares: " + qtdImpares);
        System.out.println("Números ímpares:");

        for (i = 0; i < 10; i++) {

            if (numeros[i] % 2 != 0) {
                System.out.println(numeros[i]);
            }

        }

        scanner.close();
    }
}