/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package ejercicio4.serie.fibonacci;

import java.util.Scanner;

/**
 *
 * @author samue
 */
public class Ejercicio4SerieFibonacci {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
         Scanner entrada = new Scanner(System.in);

        System.out.print("Ingrese el numero de terminos: ");
        int n = entrada.nextInt();

        int a = 0, b = 1;
        System.out.println("Serie Fibonacci:");
        for (int i = 1; i <= n; i++) {
            System.out.print(a + " ");
            int temp = a + b;
            a = b;
            b = temp;
        }

        entrada.close();
    }
    
}
