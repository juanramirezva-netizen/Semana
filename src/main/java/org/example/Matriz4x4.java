package org.example;

public class Matriz4x4 {
    public static void main(String[] args) {

        int[][] matriz = new int[4][4];
        int numero = 1;
        int sumaTotal = 0;

        for (int i = 0; i < 4; i++) {
            for (int j = 0; j < 4; j++) {
                matriz[i][j] = numero;
                numero++;
            }
        }

        System.out.println("Matriz 4x4:\n");

        for (int i = 0; i < 4; i++) {
            int sumaFila = 0;

            for (int j = 0; j < 4; j++) {
                System.out.print(matriz[i][j] + "\t");
                sumaFila += matriz[i][j];
            }

            sumaTotal += sumaFila;
            System.out.println(" | Suma fila " + (i + 1) + " = " + sumaFila);
        }

        System.out.println("\nSuma total de la matriz = " + sumaTotal);
    }
}

