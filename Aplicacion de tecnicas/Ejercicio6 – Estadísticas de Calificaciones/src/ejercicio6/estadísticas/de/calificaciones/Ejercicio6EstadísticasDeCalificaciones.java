/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package ejercicio6.estadísticas.de.calificaciones;

import java.util.Scanner;

/**
 *
 * @author samue
 */
public class Ejercicio6EstadísticasDeCalificaciones {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
         Scanner entrada = new Scanner(System.in);

        System.out.print("Ingrese el numero de estudiantes: ");
        int n = entrada.nextInt();

        double[] notas = new double[n];
        double suma = 0;
        double max = Double.MIN_VALUE;
        double min = Double.MAX_VALUE;

        for (int i = 0; i < n; i++) {
            System.out.print("Ingrese la nota del estudiante " + (i + 1) + ": ");
            notas[i] = entrada.nextDouble();
            suma += notas[i];
            if (notas[i] > max) max = notas[i];
            if (notas[i] < min) min = notas[i];
        }

        System.out.println("\nPromedio: " + (suma / n));
        System.out.println("Nota mas alta: " + max);
        System.out.println("Nota mas baja: " + min);

        entrada.close();
    }
    
}
