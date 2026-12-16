/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Pruebas;
import java.util.Scanner;
/**
 *
 * @author Alumno
 */
public class prueba {
    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        //Escribe un programa que pida al usuario una palabra y cuente cuantas vocales y consonantes tiene y mostrar el resultado en pantalla
        String palabra;
        Scanner sc = new Scanner(System.in);
        
        System.out.print("Ingresa un número: ");
        palabra = sc.next();
        palabra = palabra.toLowerCase();
        
        int vocales = 0, consonantes = 0;
        
        for (int i = 0; i < palabra.length(); i++) {
            
            char c = palabra.charAt(i);
            
            if (Character.isLetter(c)) {
                
                if (c == 'a' || c == 'e' || c == 'i' || c == 'o' || c == 'u' || c == 'á' || c == 'é' || c == 'í' || c == 'ó' || c == 'ú') {
                    vocales ++;
                } else {
                    consonantes++;
                }
            } 
        }
    }
}
       