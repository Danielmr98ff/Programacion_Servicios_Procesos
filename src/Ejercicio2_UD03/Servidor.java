package Ejercicio2_UD03;


import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.Random;

public class Servidor {
    public static void main(String[] args) {
        final int PUERTO = 5002;
        Random random = new Random();

        try (ServerSocket serverSocket = new ServerSocket(PUERTO)) {
            System.out.println("Servidor 'Adivina el número' en puerto " + PUERTO);

            while (true) {
                try (Socket clientSocket = serverSocket.accept();
                     BufferedReader entrada = new BufferedReader(new InputStreamReader(clientSocket.getInputStream()));
                     PrintWriter salida = new PrintWriter(clientSocket.getOutputStream(), true)) {

                    int numeroSecreto = random.nextInt(100) + 1;
                    int intentos = 0;

                    System.out.println("Nuevo cliente. Número secreto: " + numeroSecreto);

                    String linea;
                    while ((linea = entrada.readLine()) != null) {
                        try {
                            int intentoCliente = Integer.parseInt(linea.trim());
                            intentos++;

                            if (intentoCliente < numeroSecreto) {
                                salida.println("MAYOR");
                            } else if (intentoCliente > numeroSecreto) {
                                salida.println("MENOR");
                            } else {
                                salida.println("CORRECTO " + intentos);
                                System.out.println("Cliente acertó en " + intentos + " intentos.");
                                break;
                            }
                        } catch (NumberFormatException e) {
                            salida.println("ERROR: Envía un número válido.");
                        }
                    }

                } catch (IOException e) {
                    System.err.println("Error de comunicación con el cliente: " + e.getMessage());
                }
            }
        } catch (IOException e) {
            System.err.println("Error al iniciar el servidor en puerto " + PUERTO + ": " + e.getMessage());
        }
    }
}