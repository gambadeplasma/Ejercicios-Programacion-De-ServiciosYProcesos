
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.File;
import java.io.IOException;
import java.net.ServerSocket;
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
public class Servidor {
    
    private ServerSocket serverSocket;
    private Socket socket;
    private DataOutputStream bufferSalida = null;
    private DataInputStream bufferEntrada = null;
    final private File archivo = new File("notas.txt");
    
    Scanner sc = new Scanner(System.in);
    
    final String COMANDO_TERMINACION = "salir()";
    
    private void levantarConexion(int puerto) {
        try {
            serverSocket = new ServerSocket(puerto);
            mostrarTexto("Esperando conexión entrante en el puerto " + String.valueOf(puerto) + "...");
            socket = serverSocket.accept();
            mostrarTexto("Conexión establecida con: " + socket.getInetAddress().getHostName() + "\n\n\n");
        } catch (Exception e) {
            mostrarTexto("Error en levantarConexion(): " + e.getMessage());
            System.exit(0);
        }
    }
    
    private void flujos() {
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
            mostrarTexto("Error en enviar(): " + e.getMessage());
        }
    }

    private void cerrarConexion() {
        try {
            bufferEntrada.close();
            bufferSalida.close();
            socket.close();
        } catch (IOException e) {
          mostrarTexto("Excepción en cerrarConexion(): " + e.getMessage());
        } finally {
            mostrarTexto("Conversación finalizada....");
            System.exit(0);
        }
    }
    
    private static void mostrarTexto(String s) {
        System.out.print(s);
    }
    
    private void ejecutarConexion(int puerto) {
        Thread hilo = new Thread(new Runnable() {
            @Override
            public void run() {
                while (true) {
                    try {
                        levantarConexion(puerto);
                        flujos();
                    } finally {
                        cerrarConexion();
                    }
                }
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
                        mostrarTexto("\n[Cliente] => " + st);
                        System.out.print("\n[Usted] => ");
                    } while (!st.equals(COMANDO_TERMINACION));
                } catch (IOException e) {
                    cerrarConexion();
                }
            }
        });
        hilo.start();
    }
    
    public static void main(String[] args) {
        Servidor s = new Servidor();
        
    }
}
