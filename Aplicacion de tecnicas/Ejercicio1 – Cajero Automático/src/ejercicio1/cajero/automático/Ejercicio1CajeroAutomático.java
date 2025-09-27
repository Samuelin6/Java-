/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package ejercicio1.cajero.automático;

import java.util.Scanner;

/**
 *
 * @author samue
 */
public class Ejercicio1CajeroAutomático {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        
        Scanner entrada = new Scanner(System.in);
        double saldo = 0; 
        int opcion;

        do {
            System.out.println("\n=== Cajero Automatico ===");
            System.out.println("1. Consultar saldo");
            System.out.println("2. Depositar dinero");
            System.out.println("3. Retirar dinero");
            System.out.println("4. Salir");
            System.out.print("Elija una opcion: ");
            opcion = entrada.nextInt();

            switch (opcion) {
                case 1 -> System.out.println("Saldo actual: $" + saldo);
                case 2 -> {
                    System.out.print("Ingrese cantidad a depositar: ");
                    double deposito = entrada.nextDouble();
                    saldo += deposito;
                    System.out.println("Deposito realizado. Nuevo saldo: $" + saldo);
                }
                case 3 -> {
                    System.out.print("Ingrese cantidad a retirar: ");
                    double retiro = entrada.nextDouble();
                    if (retiro <= saldo) {
                        saldo -= retiro;
                        System.out.println("Retiro realizado. Nuevo saldo: $" + saldo);
                    } else {
                        System.out.println("Saldo insuficiente.");
                    }
                }
                case 4 -> System.out.println("Saliendo del cajero...");
                default -> System.out.println("Opcion invalida.");
            }
        } while (opcion != 4);

        entrada.close();
    }
    
}
