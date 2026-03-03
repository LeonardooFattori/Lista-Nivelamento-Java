package br.edu.ifsp.maratona;

import java.util.Scanner;

public class Ex01 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int n = scanner.nextInt();
        int c = scanner.nextInt();
        int m = scanner.nextInt();

        boolean[] ehCarimbada = new boolean[n + 1];

        for (int i = 0; i < c; i++) {
            int fig = scanner.nextInt();
            ehCarimbada[fig] = true;
        }

        int faltam = c;

        for (int i = 0; i < m; i++) {
            int comprada = scanner.nextInt();
            if (ehCarimbada[comprada]) {
                ehCarimbada[comprada] = false;
                faltam--;
            }
        }

        System.out.println(faltam);
        scanner.close();
    }
}
