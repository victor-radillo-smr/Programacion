/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package hojaCharYString;

/**
 *
 * @author Alumno
 */
public class E3 {
    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        String palabra = "Reconocer";
        String minus = palabra.toLowerCase();
        String invertida = "";
        
        for (int i = minus.length()-1; i >= 0; i--) {
            invertida = invertida + minus.charAt(i);            
        }
        if (minus.equalsIgnoreCase(invertida)){
            System.out.println("La palabra " + palabra + " es un palíndromo");
        } else {
            System.out.println("La palabra " + palabra + " no es un palíndromo");
        }
    }   
}
