package co.edu.icesi;

import java.net.ServerSocket;
import java.net.Socket;

public final class ServidorWeb {
    public static void main(String argv[]) throws Exception {
        int puerto = 2570;
        // Estableciendo el socket de escucha.
        ServerSocket socketDeEscucha = new ServerSocket(puerto);

        // Procesando las solicitudes HTTP en un ciclo infinito.
        while (true) {
            // Escuchando las solicitudes de conexión TCP.
            Socket socketConexion = socketDeEscucha.accept();

            // Construye un objeto para procesar el mensaje de solicitud HTTP.
            SolicitudHttpMultiHilos solicitud = new SolicitudHttpMultiHilos(socketConexion);

            // Crea un nuevo hilo para procesar la solicitud.
            Thread hilo = new Thread(solicitud);

            // Inicia el hilo.
            hilo.start();
        }
    }
}
