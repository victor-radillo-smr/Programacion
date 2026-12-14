/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package hojaCharYString;

/**
 *
 * @author Alumno
 */
public class E1 {
    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        String original = "Java";
        String invertido = "";
        
        for (int i =  original.length() -1; i >= 0; i--) {
            invertido = invertido + original.charAt(i);
        }
        System.out.println(invertido);
    }
}
       