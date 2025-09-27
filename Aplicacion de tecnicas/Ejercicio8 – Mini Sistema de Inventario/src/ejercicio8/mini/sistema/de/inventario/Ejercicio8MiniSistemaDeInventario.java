/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package ejercicio8.mini.sistema.de.inventario;

import java.util.ArrayList;
import java.util.Scanner;

class Producto {
    String nombre;
    double precio;
    int cantidad;

    Producto(String nombre, double precio, int cantidad) {
        this.nombre = nombre;
        this.precio = precio;
        this.cantidad = cantidad;
    }

    @Override
    public String toString() {
        return nombre + " - $" + precio + " - Cantidad: " + cantidad;
    }
}

/**
 *
 * @author samue
 */
public class Ejercicio8MiniSistemaDeInventario {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        ArrayList<Producto> inventario = new ArrayList<>();
        int opcion;

        do {
            System.out.println("\n=== Sistema de Inventario ===");
            System.out.println("1. Registrar producto");
            System.out.println("2. Mostrar productos");
            System.out.println("3. Calcular valor total inventario");
            System.out.println("4. Salir");
            System.out.print("Elija una opcion: ");
            opcion = entrada.nextInt();

            switch (opcion) {
                case 1 -> {
                    entrada.nextLine(); // limpiar buffer
                    System.out.print("Nombre: ");
                    String nombre = entrada.nextLine();
                    System.out.print("Precio: ");
                    double precio = entrada.nextDouble();
                    System.out.print("Cantidad: ");
                    int cantidad = entrada.nextInt();
                    inventario.add(new Producto(nombre, precio, cantidad));
                    System.out.println("Producto agregado.");
                }
                case 2 -> {
                    System.out.println("\nProductos registrados:");
                    if (inventario.isEmpty()) {
                        System.out.println("No hay productos.");
                    } else {
                        for (Producto p : inventario) {
                            System.out.println(p);
                        }
                    }
                }
                case 3 -> {
                    double total = 0;
                    for (Producto p : inventario) {
                        total += p.precio * p.cantidad;
                    }
                    System.out.println("Valor total del inventario: $" + total);
                }
                case 4 -> System.out.println("Saliendo...");
                default -> System.out.println("Opcion invalida.");
            }
        } while (opcion != 4);

        entrada.close();
    }
    
}
