package com.example.floyd;

import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int[][] matriz;

        System.out.println("Deseja carregar a matriz do arquivo resources/arquivo.txt?");
        System.out.print("Digite S para sim ou N para preencher manualmente: ");
        String resposta = scanner.nextLine().trim();

        if (resposta.equalsIgnoreCase("S")) {
            matriz = carregarMatrizDoArquivo("arquivo.txt");
        } else {
            matriz = criarMatrizManual(scanner);
        }

        System.out.println();
        System.out.println("Matriz gerada:");
        imprimirMatriz(matriz);
        int origem = -1;
        int destino = -1;
        int n = matriz[0].length;

        System.out.print("Qual a origem?");
        String respOrigem = scanner.nextLine().trim();
        try {
            origem = Integer.parseInt(respOrigem);
        } catch (Exception e) {
            System.out.print("Erro ao converter stirng");
            System.exit(0);
            return;
        }

        System.out.print("Qual o destino?");
        String respDest = scanner.nextLine().trim();
        try {
            destino = Integer.parseInt(respDest);
        } catch (Exception e) {
            System.out.print("Erro ao converter stirng");
            System.exit(0);
            return;
        }
        if (origem > n || destino > n) {
            System.out.println("Origem ou destino inválidos");
            System.exit(0);
            return;
        }
        int noAtual = 0;
        for (int i = 0; i < n; i++) {
            noAtual = i;
            for (int j = 0; j < n; j++) {
                for (int k = 0; k < n; k++) {
                    // ...
                }
            }
        }

        scanner.close();
    }

    private int definirOrigem() {
        return 0;
    }

    private int definirDestino() {
        return 0;
    }

    private static int[][] criarMatrizManual(Scanner scanner) {
        System.out.print("Quantos vértices terá a matriz? ");
        int n = Integer.parseInt(scanner.nextLine());

        int[][] matriz = new int[n][n];

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {

                if (i == j) {
                    matriz[i][j] = 0;
                } else {
                    System.out.print("Qual o valor de " + (i + 1) + " para " + (j + 1) + "? ");
                    matriz[i][j] = Integer.parseInt(scanner.nextLine());
                }
            }
        }

        return matriz;
    }

    private static int[][] carregarMatrizDoArquivo(String nomeArquivo) {
        List<int[]> linhas = new ArrayList<>();

        try {
            InputStream inputStream = Main.class.getClassLoader().getResourceAsStream(nomeArquivo);

            if (inputStream == null) {
                throw new RuntimeException("Arquivo não encontrado em src/main/resources/" + nomeArquivo);
            }

            BufferedReader reader = new BufferedReader(
                    new InputStreamReader(inputStream, StandardCharsets.UTF_8));

            String linha;

            while ((linha = reader.readLine()) != null) {
                linha = linha.trim();

                String[] valores = linha.split("\\s+");
                int[] linhaMatriz = new int[valores.length];

                for (int i = 0; i < valores.length; i++) {
                    linhaMatriz[i] = Integer.parseInt(valores[i]);
                }

                linhas.add(linhaMatriz);
            }

            reader.close();

        } catch (Exception e) {
            throw new RuntimeException("Erro ao carregar matriz do arquivo: " + e.getMessage(), e);
        }

        int n = linhas.size();
        int[][] matriz = new int[n][n];

        for (int i = 0; i < n; i++) {
            matriz[i] = linhas.get(i);
        }

        return matriz;
    }

    private static void imprimirMatriz(int[][] matriz) {
        for (int i = 0; i < matriz.length; i++) {
            for (int j = 0; j < matriz[i].length; j++) {
                System.out.printf("%5d", matriz[i][j]);
            }
            System.out.println();
        }
    }
}