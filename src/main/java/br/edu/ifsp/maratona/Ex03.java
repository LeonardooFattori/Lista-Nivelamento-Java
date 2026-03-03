package br.edu.ifsp.maratona;

import java.util.Scanner;

public class Ex03 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int n = scanner.nextInt();
        int m = scanner.nextInt();

        int[][] campo = new int[n][m];

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {
                campo[i][j] = scanner.nextInt();
            }
        }

        int maiorSoma = 0;

        for (int i = 0; i < n; i++) {
            int somaLinha = 0;
            for (int j = 0; j < m; j++) {
                somaLinha += campo[i][j];
            }
            if (somaLinha > maiorSoma) {
                maiorSoma = somaLinha;
            }
        }

        for (int j = 0; j < m; j++) {
            int somaColuna = 0;
            for (int i = 0; i < n; i++) {
                somaColuna += campo[i][j];
            }
            if (somaColuna > maiorSoma) {
                maiorSoma = somaColuna;
            }
        }

        System.out.println(maiorSoma);
        scanner.close();
    }
}
