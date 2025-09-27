/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package ejercicio3.números.primos;

import java.util.Scanner;

/**
 *
 * @author samue
 */
public class Ejercicio3NúmerosPrimos {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
       Scanner entrada = new Scanner(System.in);

        System.out.print("Ingrese un numero: ");
        int num = entrada.nextInt();
        boolean esPrimo = true;

        if (num <= 1) esPrimo = false;
        else {
            for (int i = 2; i <= num / 2; i++) {
                if (num % i == 0) {
                    esPrimo = false;
                    break;
                }
            }
        }

        if (esPrimo) {
            System.out.println(num + " es primo.");
        } else {
            System.out.println(num + " no es primo.");
        }

        entrada.close();
    }
    
}
