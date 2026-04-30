import java.io.*;
import java.net.*;

class HiloCliente extends Thread {

    private Socket socket;

    public HiloCliente(Socket socket) {
        this.socket = socket;
    }

    public void run() {
        try (
            BufferedReader entrada = new BufferedReader(new InputStreamReader(socket.getInputStream()));
            PrintWriter salida = new PrintWriter(socket.getOutputStream(), true);
        ) {
            String mensaje;

            while ((mensaje = entrada.readLine()) != null) {

                System.out.println("Petición: " + mensaje);

                String respuesta = Servidor.procesarPeticion(mensaje);
                salida.println(respuesta);

                if (mensaje.equalsIgnoreCase("SALIR")) {
                    break;
                }
            }

            socket.close();
            System.out.println("Cliente desconectado");

        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}