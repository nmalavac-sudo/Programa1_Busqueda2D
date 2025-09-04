/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.programa1_busqueda2d;


import java.util.Scanner;

public class Programa1_Busqueda2D {
    public static void main(String[] args) {
        // Declarar matriz 3x3
        int[][] matriz = {
            {9, 2, 7},
            {5, 1, 8},
            {6, 3, 4}
        };

        System.out.println("Matriz:");
        imprimirMatriz(matriz);

        try ( // Pedir número a buscar
                Scanner sc = new Scanner(System.in)) {
            System.out.print("\nIngrese el número a buscar: ");
            int buscado = sc.nextInt();
            
            // Buscar número en la matriz
            boolean encontrado = false;
            for (int i = 0; i < matriz.length; i++) {
                for (int j = 0; j < matriz[i].length; j++) {
                    if (matriz[i][j] == buscado) {
                        System.out.println("Número " + buscado + " encontrado en posición [" + i + "][" + j + "]");
                        encontrado = true;
                    }
                }
            }
            
            if (!encontrado) {
                System.out.println("El número " + buscado + " no está en la matriz.");
            }
        }
    }

    // Método para imprimir la matriz
    public static void imprimirMatriz(int[][] matriz) {
        for (int[] matriz1 : matriz) {
            for (int j = 0; j < matriz1.length; j++) {
                System.out.print(matriz1[j] + " ");
            }
            System.out.println();
        }
}
}
