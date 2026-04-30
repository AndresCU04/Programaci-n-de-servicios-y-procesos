import java.io.*;
import java.net.*;

public class Servidor {

    private static int stock = 100;
    private static final int PUERTO = 5056;

    public static void main(String[] args) {
        System.out.println("Servidor iniciado en puerto " + PUERTO);

        try (ServerSocket servidor = new ServerSocket(PUERTO)) {

            while (true) {
                Socket cliente = servidor.accept();
                System.out.println("Cliente conectado: " + cliente.getInetAddress());

                new HiloCliente(cliente).start();
            }

        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public synchronized static String procesarPeticion(String peticion) {

        String[] partes = peticion.split(" ");
        String comando = partes[0];

        switch (comando) {

            case "CONSULTAR":
                return "Stock actual: " + stock;

            case "SUMAR":
                if (partes.length < 2) return "Error: falta cantidad";

                try {
                    int cantidad = Integer.parseInt(partes[1]);
                    if (cantidad <= 0) return "Error: cantidad inválida";

                    stock += cantidad;
                    return "Stock actualizado: " + stock;

                } catch (NumberFormatException e) {
                    return "Error: formato incorrecto";
                }

            case "RESTAR":
                if (partes.length < 2) return "Error: falta cantidad";

                try {
                    int cantidad = Integer.parseInt(partes[1]);
                    if (cantidad <= 0) return "Error: cantidad inválida";

                    if (stock - cantidad < 0) {
                        return "Error: stock insuficiente";
                    }

                    stock -= cantidad;
                    return "Stock actualizado: " + stock;

                } catch (NumberFormatException e) {
                    return "Error: formato incorrecto";
                }

            case "SALIR":
                return "Desconectando...";

            default:
                return "Comando no válido";
        }
    }
}
