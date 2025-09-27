/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package practica1;

import java.util.Scanner;

/**
 *
 * @author samue
 */
public class Practica1 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        
        Scanner entrada = new Scanner(System.in); // Crear objeto Scanner
        String nombre;
        
        
        System.out.print("Ingrese el Nombre del estudiante: ");
        nombre = entrada.nextLine();
        
        double suma = 0;
        int contadora =0;
        for(int i=1; i<=3; i++){
            System.out.print("Ingrese la Nota " + i + ":");
            suma += entrada.nextDouble();
            
            contadora++;
            
        }
        double promedio = suma / contadora;
        System.out.println("Promedio:"+promedio);
        
        if(promedio >=7){
            System.out.println(nombre  + "APROBADO:");
            
        } else {
            System.out.println(nombre  + "REPROBADO:");
        }
    }
    
}
