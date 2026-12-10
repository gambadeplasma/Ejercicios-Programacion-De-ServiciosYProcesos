
import java.io.DataInputStream;
import java.io.DataOutputStream;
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
    private DataInputStream bufferEntrada = null;
    private DataOutputStream bufferSalida = null;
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
    
    private void recibirDatos() {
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


    private void enviar(String s) {
        try {
            bufferSalida.writeUTF(s);
            bufferSalida.flush();
        } catch (IOException e) {
            mostrarTexto("Error en enviar(): " + e.getMessage());
        }
    }

    private static void mostrarTexto(String s) {
        System.out.print(s);
    }

    private void escribirDatos() {
        while (true) {
            System.out.print("[Usted] => ");
            enviar(sc.nextLine());   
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

    private void ejecutarConexion(int puerto) {
        Thread hilo = new Thread(new Runnable() {
            @Override
            public void run() {
                while (true) {
                    try {
                        levantarConexion(puerto);
                        flujos();
                        recibirDatos();
                    } finally {
                        cerrarConexion();
                    }
                }
            }
        });
        hilo.start();
    }

    public static void main(String[] args) throws IOException {
        Servidor s = new Servidor();
        Scanner sc = new Scanner(System.in);

        mostrarTexto("Ingresa el puerto [5050 por defecto]: ");
        String puerto = sc.nextLine();
        if (puerto.length() <= 0) puerto = "5050";
        s.ejecutarConexion(Integer.parseInt(puerto));
        s.escribirDatos();
    }
    
    private String[] separarTexto(String s) {
                
        String[] texto = s.split(", ");        
        return texto;
    }
    
    private int operar(String[] texto) {
        
        switch(texto[0]) {
            
            case "1": return suma(Integer.parseInt(texto[1]), Integer.parseInt(texto[2]));
            case "2": return resta(Integer.parseInt(texto[1]), Integer.parseInt(texto[2]));
            case "3": return producto(Integer.parseInt(texto[1]), Integer.parseInt(texto[2]));
            case "4": return division(Integer.parseInt(texto[1]), Integer.parseInt(texto[2]));
            default: return 0;
        }
    }
    
    private int suma(int x, int y) {
        
        int num = x + y;
        return num;
    }
    
    private int resta(int x, int y) {
        
        if (x > y) {
            return x - y;
        } else {
            return y - x;
        }
    }
    
    private int producto(int x, int y) {
        
        int num = x * y;
        return num;
    }
    
    private int division(int x, int y) {
        
        if (x > y) {
            return x / y;
        } else {
            return y / x;
        }
    }    
}
