/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package ejercicio7.juego.de.adivinar.el.número;

import java.util.Scanner;
import java.util.Random;

/**
 *
 * @author samue
 */
public class Ejercicio7JuegoDeAdivinarElNúmero {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        Random random = new Random();

        int secreto = random.nextInt(100) + 1;
        int intento, contador = 0;

        System.out.println("Adivina el numero (entre 1 y 100):");

        do {
            intento = entrada.nextInt();
            contador++;

            if (intento > secreto) {
                System.out.println("Demasiado alto.");
            } else if (intento < secreto) {
                System.out.println("Demasiado bajo.");
            } else {
                System.out.println("Felicidades! Lo lograste en " + contador + " intentos.");
            }
        } while (intento != secreto);

        entrada.close();
    }
    
}
