package Ejercicio1_UD03;


    import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.ServerSocket;
import java.net.Socket;

    public class Servidor{
        public static void main(String[] args) {
            final int PUERTO = 5000;


            try (ServerSocket serverSocket = new ServerSocket(PUERTO)) {
                System.out.println("Servidor eco escuchando en puerto " + PUERTO);


                while (true) {
                    System.out.println("Esperando nuevo cliente...");


                    try (Socket clientSocket = serverSocket.accept();
                         BufferedReader entrada = new BufferedReader(new InputStreamReader(clientSocket.getInputStream()));
                         PrintWriter salida = new PrintWriter(clientSocket.getOutputStream(), true)) {

                        System.out.println("Cliente conectado: " + clientSocket.getInetAddress());

                        String linea;

                        while ((linea = entrada.readLine()) != null) {
                            if (linea.equalsIgnoreCase("FIN")) {
                                System.out.println("Cliente solicita cierre.");
                                break;
                            }

                            System.out.println("Recibido: " + linea);

                            salida.println(linea.toUpperCase());
                        }

                    } catch (IOException e) {
                        System.err.println("Error en la comunicación con el cliente: " + e.getMessage());
                    }
                }
            } catch (IOException e) {
                System.err.println("Error al iniciar el servidor en el puerto " + PUERTO + ": " + e.getMessage());
            }
        }
    }

