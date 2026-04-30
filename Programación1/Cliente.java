import java.io.*;
import java.net.*;
import java.util.Scanner;

public class Cliente {

    public static void main(String[] args) {

        String host = "localhost";
        int puerto = 5056;

        try (
            Socket socket = new Socket(host, puerto);
            BufferedReader entrada = new BufferedReader(new InputStreamReader(socket.getInputStream()));
            PrintWriter salida = new PrintWriter(socket.getOutputStream(), true);
            Scanner sc = new Scanner(System.in);
        ) {

            System.out.println("-----Conectado al servidor-----");

            int opcion = 0;

            do {
                System.out.println("\n--- MENÚ ---");
                System.out.println("1. Consultar stock");
                System.out.println("2. Sumar stock");
                System.out.println("3. Restar stock");
                System.out.println("4. Salir");
                System.out.print("Elige una opción: ");

                if (!sc.hasNextInt()) {
                    System.out.println("Introduce un número");
                    sc.next();
                    continue;
                }

                opcion = sc.nextInt();

                switch (opcion) {

                    case 1:
                        salida.println("CONSULTAR");
                        break;

                    case 2:
                        System.out.print("Cantidad a sumar--->");
                        if (!sc.hasNextInt()) {
                            System.out.println("Cantidad inválida");
                            sc.next();
                            continue;
                        }
                        int sumar = sc.nextInt();
                        salida.println("SUMAR " + sumar);
                        break;

                    case 3:
                        System.out.print("Cantidad a restar--->");
                        if (!sc.hasNextInt()) {
                            System.out.println("Cantidad inválida");
                            sc.next();
                            continue;
                        }
                        int restar = sc.nextInt();
                        salida.println("RESTAR " + restar);
                        break;

                    case 4:
                        salida.println("SALIR");
                        break;

                    default:
                        System.out.println("Opción no válida");
                        continue;
                }

                String respuesta = entrada.readLine();
                System.out.println("Servidor: " + respuesta);

            } while (opcion != 4);

            System.out.println("Conexión cerrada");

        } catch (IOException e) {
            System.out.println("Error de conexión: " + e.getMessage());
        }
    }
}