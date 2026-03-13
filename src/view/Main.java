package view;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        int[] numeros = new int[10];
        int i;

        for (i = 0; i < 10; i++) {

            System.out.println("Digite um número: ");
            numeros[i] = scanner.nextInt();

        }

        System.out.println("Novos valores do array:");

        for (i = 0; i < 10; i++) {

            if (numeros[i] % 2 == 0) {
                numeros[i] = numeros[i] + 1;
            } else {
                numeros[i] = numeros[i] - 1;
            }

            System.out.println(numeros[i]);
        }

        scanner.close();
    }
}