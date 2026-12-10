import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.net.Socket;
import java.util.Scanner;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author Alumno Mañana
 */
public class Cliente {
    
    private Socket socket;
    private DataInputStream bufferEntrada = null;
    private DataOutputStream bufferSalida = null;
    
    Scanner sc = new Scanner(System.in);
    
    final String COMANDO_TERMINACION = "salir()";
    
    private void levantarConexion(String ip, int puerto) {
        try {
            socket = new Socket(ip, puerto);
            mostrarTexto("Conectado a :" + socket.getInetAddress().getHostName());
        } catch (Exception e) {
            mostrarTexto("Excepción al levantar conexión: " + e.getMessage());
            System.exit(0);
        }
    }

    private void abrirFlujos() {
        try {
            bufferEntrada = new DataInputStream(socket.getInputStream());
            bufferSalida = new DataOutputStream(socket.getOutputStream());
            bufferSalida.flush();
        } catch (IOException e) {
            mostrarTexto("Error en la apertura de flujos");
        }
    }
    
    private void enviar(String s) {
        try {
            bufferSalida.writeUTF(s);
            bufferSalida.flush();
        } catch (IOException e) {
            mostrarTexto("IOException on enviar");
        }
    }
    
    private void cerrarConexion() {
        try {
            bufferEntrada.close();
            bufferSalida.close();
            socket.close();
            mostrarTexto("Conexión terminada");
        } catch (IOException e) {
            mostrarTexto("IOException on cerrarConexion()");
        }finally{
            System.exit(0);
        }
    }

    private void ejecutarConexion(String ip, int puerto) {
        Thread hilo = new Thread(new Runnable() {
            @Override
            public void run() {
                
            }
        });
        hilo.start();
    }
    
    private void recibirMensaje() {
        Thread hilo = new Thread(new Runnable() {
            @Override
            public void run() {
                String st = "";
                try {
                    do {
                        st = (String) bufferEntrada.readUTF();
                        mostrarTexto("\n[Servidor] => " + st);
                        System.out.print("\n[Usted] => ");
                    } while (!st.equals(COMANDO_TERMINACION));
                } catch (IOException e) {}
            }
        });
        hilo.start();
    }
    
    private void escribirMensaje() {
        Thread hilo = new Thread(new Runnable() {
            @Override
            public void run() {
                String entrada = "";
                while (true) {
                    System.out.print("[Usted] => ");
                    entrada = sc.nextLine();
                    if(entrada.length() > 0) {
                        enviar(entrada);
                    }
                }
            }
        });
        hilo.start();
    }
    
    private static void mostrarTexto(String s) {
        System.out.println(s);
    }
    
    private static void menu() {
        
        System.out.println("Introduce una opción: ");
        System.out.println("1. Mostrar nota media");
        System.out.println("2. Mostrar todas las notas");
        System.out.println("3. Mostrar la nota de un alumno");
        System.out.println("4. Añadir una nota");
    }
    
    public static void main(String[] args) {

    }
}
