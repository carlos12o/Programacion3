/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package recorderis;

import Clases.Persona;

/**
 *
 * @author Estudiantes
 */
public class Main {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        
        // LLAMADO AL CONSTRUCTOR SIN ARGUMENTOS
        Persona P = new Persona();
        
        P.setCedula(46484321);
        System.out.println("El valor asignado actualmente a la cedula es: " + P.getCedula());
        //LAMADO AL CONSTRUCTOR CON ARGUMENTOS
        Persona P2 = new Persona(123456 , "Carlos");
    }
    
}
