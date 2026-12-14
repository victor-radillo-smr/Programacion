/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package hojaCharYString;

/**
 *
 * @author Alumno
 */
public class E4 {
    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        String password = "Clave2024";
        int mayusculas = 0;
        int minusculas = 0;
        int digitos = 0;
        
        for (int i = 0; i < password.length(); i++) {
            char c = password.charAt(i);
            
            if (Character.isUpperCase(c)) {
                mayusculas++;
            } else if (Character.isLowerCase(c)){
                minusculas ++;
            } else if (Character.isDigit(c)){
                digitos++;
            }
        }
        System.out.println("");
    }   
}
