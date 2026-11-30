package Ejercicio1_UD03;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.Socket;
import java.util.Scanner;

    public class Cliente {
        public static void main(String[] args) {
            final String HOST = "localhost";
            final int PUERTO = 5000;

            try (Socket socket = new Socket(HOST, PUERTO);
                 BufferedReader entradaServidor = new BufferedReader(new InputStreamReader(socket.getInputStream()));
                 PrintWriter salidaServidor = new PrintWriter(socket.getOutputStream(), true);
                 Scanner teclado = new Scanner(System.in)) {

                System.out.println("Conectado al servidor eco. Escribe mensajes (FIN para salir):");

                while (true) {
                    String mensaje = teclado.nextLine();

                    salidaServidor.println(mensaje);

                    if (mensaje.equalsIgnoreCase("FIN")) {
                        break;
                    }

                    String respuesta = entradaServidor.readLine();
                    if (respuesta != null) {
                        System.out.println("Servidor: " + respuesta);
                    } else {
                        System.out.println("El servidor cerró la conexión inesperadamente.");
                        break;
                    }
                }

                System.out.println("Cliente finalizado.");

            } catch (IOException e) {
                System.err.println("No se pudo conectar con el servidor: " + e.getMessage());
            }
        }
    }


