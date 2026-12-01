
import java.nio.file.Files;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author Alumno Mañana
 */
public class HiloAlumno extends Thread {
    private String nombre;
    private String apellido;
    private Files archivo;
    
    public HiloAlumno(String nombre, String apellido) {
        this.nombre = nombre;
        this.apellido = apellido;
        this.archivo = archivo;
    }
    
    private void escribirNombre() {
        
    }

    @Override
    public void run() {
        super.run(); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/OverriddenMethodBody
    }
    
    
}
