package ServidorTCP;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetAddress;
import java.net.SocketException;
import java.util.ArrayList;

public class Servidor_TCP {
    // Definimos el tamaño máximo en bytes a recibir
    private final static int MAX_BYTES = 1400;
    // Definimos la codificación
    private final static String COD_TEXTO = "UTF-8";
    
    //Lista de Clientes
    ArrayList<Cliente_TCP> clientes = new ArrayList<Cliente_TCP>();

    public static void main(String[] args) {
    	
    	//Lectura de parametros
        // Pasaremos como argumentos el host y el puerto del servidor
        if (args.length < 2) {
            System.err.println("ERROR, indicar: host_servidor puerto");
            System.exit(1);
        }

        String nomHost = args[0];
        int numPuerto = Integer.parseInt(args[1]);
        
        
        

        try {
            // Creamos el datagrama
            DatagramSocket clientSocket = new DatagramSocket();
            
            // Creamos los buffers para lectura
            InputStreamReader isrStdIn = new InputStreamReader(System.in, COD_TEXTO);
            BufferedReader brStdIn = new BufferedReader(isrStdIn);

            String lineaLeida;
            System.out.println("Introducir líneas. Línea vacía para terminar.");
            System.out.print("Línea>");

            // Mientras no introduzcan la línea vacía
            while ((lineaLeida = brStdIn.readLine()) != null && lineaLeida.length() > 0) {
                // Preparamos el datagrama para el envío con la IP y puerto del servidor
                InetAddress IPServidor = InetAddress.getByName(nomHost);
                byte[] b = lineaLeida.getBytes(COD_TEXTO);
                DatagramPacket paqueteEnviado = new DatagramPacket(b, b.length, IPServidor, numPuerto);

                // Conectamos el socket al servidor
                clientSocket.connect(IPServidor, numPuerto);

                // Enviamos el texto
                clientSocket.send(paqueteEnviado);

                // Preparamos para recibir la respuesta
                byte[] datosRecibidos = new byte[MAX_BYTES];
                DatagramPacket paqueteRecibido = new DatagramPacket(datosRecibidos, datosRecibidos.length);

                // Recibimos la respuesta sobre el mismo socket que enviamos
                clientSocket.receive(paqueteRecibido);

                // Pasamos la respuesta a String
                String respuesta = new String(paqueteRecibido.getData(), 0, paqueteRecibido.getLength(), COD_TEXTO);
                System.out.printf("Datagrama recibido de %s:%d: %s\n", paqueteRecibido.getAddress(), paqueteRecibido.getPort(), respuesta);
                System.out.print("Línea>");
                
            }//while
            
            clientSocket.close();
          
            
        } catch (SocketException ex) {
            System.out.println("Excepción de sockets");
            ex.printStackTrace();
        } catch (IOException ex) {
            System.out.println("Excepción de E/S");
            ex.printStackTrace();
        }
    }
}