package ServidorTCP;

import java.io.*;
import java.net.*;

public class Cliente_TCP {
    private final static String COD_TEXTO = "UTF-8";

    public static void main(String[] args) {
        if (args.length < 2) {
            System.err.println("ERROR, indicar: host_servidor puerto");
            System.exit(1);
        }

        String nomHost = args[0];
        int numPuerto = Integer.parseInt(args[1]);

        try {
            // Creamos el socket para la comunicación
            Socket socketComunicacion = new Socket(nomHost, numPuerto);
            System.out.println("Conectado a servidor.");

            InputStream isDeServidor = socketComunicacion.getInputStream();
            OutputStream osAServidor = socketComunicacion.getOutputStream();

            InputStreamReader isrDeServidor = new InputStreamReader(isDeServidor, COD_TEXTO);
            BufferedReader brDeServidor = new BufferedReader(isrDeServidor);

            OutputStreamWriter oswAServidor = new OutputStreamWriter(osAServidor, COD_TEXTO);
            BufferedWriter bwAServidor = new BufferedWriter(oswAServidor);

            // Para leer de entrada estándar
            BufferedReader stdIn = new BufferedReader(new InputStreamReader(System.in));
            String userInput;

            System.out.println("Introducir líneas. Línea vacía para terminar.");
            while ((userInput = stdIn.readLine()) != null && userInput.length() > 0) {
                bwAServidor.write(userInput + "\n");
                bwAServidor.flush();
                System.out.println("Echo from server: " + brDeServidor.readLine());
            }

            socketComunicacion.close();
            System.exit(0);

        } catch (IOException e) {
            System.err.println("ERROR");
            e.printStackTrace();
            System.exit(1);
        }
    }
}