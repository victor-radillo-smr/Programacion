/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package hojaDeEjercicios1;

import java.util.Scanner;

/**
 *
 * @author Alumno
 */
public class E7Comparar {
    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        System.out.print("Introduce la primera cadena: ");
        String cadena1 = sc.nextLine();
        System.out.print("Introduce la segunda cadena: ");
        String cadena2 = sc.nextLine();
        
        System.out.println("Ahora compararemos ambas cadenas para ver si contienen lo mismo si no es el caso juntaremos ambas cadenas ");
        
        if (cadena1.equalsIgnoreCase(cadena2)){
            System.out.println("Las cadenas contienen lo mismo.");
        } else {
            System.out.println("Las cadenas no son iguales");
            System.out.println(cadena1.toUpperCase() + " " + cadena2.toUpperCase());
        }
    }
}
