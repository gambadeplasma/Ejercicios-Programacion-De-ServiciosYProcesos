import java.net.*;
import java.io.*;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;
import java.util.Scanner;

public class Servidor {

    private Socket socket;
    private ServerSocket serverSocket;
    private DataInputStream bufferDeEntrada = null;
    private DataOutputStream bufferDeSalida = null;
    Scanner escaner = new Scanner(System.in);
    final String COMANDO_TERMINACION = "salir()";
    private final File NOTAS;

    public Servidor(Path archivo) {
        this.NOTAS = archivo.toFile();
    }

    public void levantarConexion(int puerto) {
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

    public void flujos() {
        try {
            bufferDeEntrada = new DataInputStream(socket.getInputStream());
            bufferDeSalida = new DataOutputStream(socket.getOutputStream());
            bufferDeSalida.flush();
        } catch (IOException e) {
            mostrarTexto("Error en la apertura de flujos");
        }
    }

    public void recibirDatos() {
        String st = "";
        try {
            do {
                st = (String) bufferDeEntrada.readUTF();
                mostrarTexto("\n[Cliente] => " + st);
                System.out.print("\n[Usted] => ");
            } while (!st.equals(COMANDO_TERMINACION));
        } catch (IOException e) {
            cerrarConexion();
        }
    }

    public void enviar(String s) {
        try {
            bufferDeSalida.writeUTF(s);
            bufferDeSalida.flush();
        } catch (IOException e) {
            mostrarTexto("Error en enviar(): " + e.getMessage());
        }
    }

    public static void mostrarTexto(String s) {
        System.out.print(s);
    }

    public void escribirDatos() {
        while (true) {
            System.out.print("[Usted] => ");
            enviar(escaner.nextLine());
        }
    }

    public void cerrarConexion() {
        try {
            bufferDeEntrada.close();
            bufferDeSalida.close();
            socket.close();
        } catch (IOException e) {
            mostrarTexto("Excepción en cerrarConexion(): " + e.getMessage());
        } finally {
            mostrarTexto("Conversación finalizada....");
            System.exit(0);

        }
    }

    public void ejecutarConexion(int puerto) {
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
        Servidor s = new Servidor(Path.of("notas.txt"));
        Scanner sc = new Scanner(System.in);

        mostrarTexto("Ingresa el puerto [5050 por defecto]: ");
        String puerto = sc.nextLine();
        if (puerto.length() <= 0) {
            puerto = "5050";
        }
        s.ejecutarConexion(Integer.parseInt(puerto));
        s.escribirDatos();
    }

    public void hacerMedia(File fichero) {
        
        
    }

    public String verTodasNotas(File fichero) {

        String str = "", linea;

        try (BufferedReader lector = new BufferedReader(new FileReader(fichero))) {

            while ((linea = lector.readLine()) != null) {
                str += linea + "\n";
            }

        } catch (FileNotFoundException e) {

            System.err.println(e.getMessage());

        } catch (IOException e) {

            System.err.println(e.getMessage());

        }

        return str;
    }

    public String verUnaNota(File fichero, String nombre) {

        String linea;

        try (BufferedReader br = new BufferedReader(new FileReader(fichero))) {

            while ((linea = br.readLine()) != null) {

                if (linea.startsWith(nombre + " ")) {
                    int posicion = linea.indexOf(" ");
                    String nota = linea.substring(posicion + 1);

                    return nota;
                }
            }

        } catch (IOException e) {

            System.err.println(e.getMessage());

        }

        return "Alumno no encontrado";

    }

    public void añadirUnAlumno(File fichero, String nombre, int nota) {
        
        try {
            
            Files.writeString(Path.of(fichero.getPath()), nombre + " " + nota + "\n", StandardOpenOption.CREATE, StandardOpenOption.APPEND);
        
        } catch (IOException e) {
            System.err.println(e.getMessage());
        }
        
    }
}