import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.net.Socket;

public class Cliente {
    
    private Socket socket;
    private DataInputStream bufferEntrada = null;
    private DataOutputStream bufferSalida = null;
    
    final private String COMANDO_TERMINACION = "salir()";
    
    
}
