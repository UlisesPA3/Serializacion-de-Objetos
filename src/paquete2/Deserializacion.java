/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package paquete2;

import azc.uam.mx.Contacto;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.util.logging.Level;
import java.util.logging.Logger;

/**
 *
 * @author Alumno28
 */
public class Deserializacion {
    public static void main(String [] args){
        Contacto c;
        FileInputStream fi;
        ObjectInputStream ent;
        
        try {
            fi= new FileInputStream("agenta.txt");
            ent = new ObjectInputStream(fi);
            c=(Contacto) ent.readObject(); //Deserializacion
            System.out.println("Objeto deserializado");
            System.out.println(c);
        } catch (FileNotFoundException ex) {
            System.out.println("Excepcion: " + ex.getMessage());
        } catch (IOException ex2) {
            System.out.println("Excepcion: " + ex2.getMessage());
        } catch (ClassNotFoundException ex3) {
            System.out.println("Excepcion: " + ex3.getMessage());
        }
        
        
    }
    
}
