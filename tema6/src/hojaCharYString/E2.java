/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package hojaCharYString;

/**
 *
 * @author Alumno
 */
public class E2 {
    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        String frase = "Hola, que tal";
        frase = frase.toLowerCase();
        int vocales = 0;
        
        for (int i = 0; i <frase.length(); i++) {
            char c =frase.charAt(i);
            if (c == 'a' ||c == 'e' || c == 'o' || c == 'u') {
                vocales++;
            }  
        }
        System.out.println("En ese string hay " + vocales + " vocales.");
    }   
}
