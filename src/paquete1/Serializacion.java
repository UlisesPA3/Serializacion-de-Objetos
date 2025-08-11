/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package paquete1;

import azc.uam.mx.Contacto;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectOutputStream;
import java.util.logging.Level;
import java.util.logging.Logger;

/**
 *
 * @author Alumno28
 */
public class Serializacion {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        
        Contacto unContacto = new Contacto("Ulises","Pérez", "uli45360@gmail.com", "5572041055");
        FileOutputStream fo;
        ObjectOutputStream sal;
        
        try {
            fo= new FileOutputStream("agenta.txt");
            sal = new ObjectOutputStream(fo);
            sal.writeObject(unContacto); //Serializacion
            System.out.println("Objeto serializado");
        } catch (FileNotFoundException ex) {
            System.out.println("Excepcion: "+ ex.getMessage());
        } catch (IOException ex2) {
            System.out.println("Excepcion: " + ex2.getMessage());
        }
    }
    
}
