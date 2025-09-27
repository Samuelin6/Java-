/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package ejercicio2.calculadora.avanzada;

import java.util.Scanner;

/**
 *
 * @author samue
 */
public class Ejercicio2CalculadoraAvanzada {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        int opcion;

        do {
            System.out.println("\n=== Calculadora ===");
            System.out.println("1. Suma");
            System.out.println("2. Resta");
            System.out.println("3. Multiplicacion");
            System.out.println("4. Division");
            System.out.println("5. Potencia");
            System.out.println("6. Raiz cuadrada");
            System.out.println("7. Salir");
            System.out.print("Elija una opcion: ");
            opcion = entrada.nextInt();

            switch (opcion) {
                case 1 -> {
                    System.out.print("Ingrese dos numeros: ");
                    double a = entrada.nextDouble();
                    double b = entrada.nextDouble();
                    System.out.println("Resultado: " + (a + b));
                }
                case 2 -> {
                    System.out.print("Ingrese dos numeros: ");
                    double a = entrada.nextDouble();
                    double b = entrada.nextDouble();
                    System.out.println("Resultado: " + (a - b));
                }
                case 3 -> {
                    System.out.print("Ingrese dos numeros: ");
                    double a = entrada.nextDouble();
                    double b = entrada.nextDouble();
                    System.out.println("Resultado: " + (a * b));
                }
                case 4 -> {
                    System.out.print("Ingrese dos numeros: ");
                    double a = entrada.nextDouble();
                    double b = entrada.nextDouble();
                    if (b != 0) {
                        System.out.println("Resultado: " + (a / b));
                    } else {
                        System.out.println("Error: division entre cero.");
                    }
                }
                case 5 -> {
                    System.out.print("Ingrese base y exponente: ");
                    double base = entrada.nextDouble();
                    double exp = entrada.nextDouble();
                    System.out.println("Resultado: " + Math.pow(base, exp));
                }
                case 6 -> {
                    System.out.print("Ingrese un numero: ");
                    double n = entrada.nextDouble();
                    System.out.println("Resultado: " + Math.sqrt(n));
                }
                case 7 -> System.out.println("Saliendo de la calculadora...");
                default -> System.out.println("Opcion invalida.");
            }
        } while (opcion != 7);

        entrada.close();
    }
    
}
