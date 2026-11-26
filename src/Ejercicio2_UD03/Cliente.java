package Ejercicio2_UD03;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.Socket;
import java.util.Scanner;

public class Cliente{
    public static void main(String[] args) {
        final String HOST = "localhost";
        final int PUERTO = 5002;

        try (Socket socket = new Socket(HOST, PUERTO);
             BufferedReader entradaServidor = new BufferedReader(new InputStreamReader(socket.getInputStream()));
             PrintWriter salidaServidor = new PrintWriter(socket.getOutputStream(), true);
             Scanner teclado = new Scanner(System.in)) {

            System.out.println("Conectado al juego 'Adivina el número'.");
            System.out.println("He pensado un número entre 1 y 100. Adivínalo.");

            while (true) {
                String entradaUsuario = teclado.nextLine().trim();

                try {
                    Integer.parseInt(entradaUsuario);
                } catch (NumberFormatException e) {
                    System.out.println("Por favor, introduce un número entero válido.");
                    continue;
                }

                salidaServidor.println(entradaUsuario);

                String respuesta = entradaServidor.readLine();
                if (respuesta == null) {
                    System.out.println("El servidor cerró la conexión inesperadamente.");
                    break;
                }

                System.out.println(respuesta);

                if (respuesta.startsWith("CORRECTO")) {
                    System.out.println("¡Enhorabuena!");
                    break;
                }
            }

        } catch (IOException e) {
            System.err.println("No se pudo conectar con el servidor: " + e.getMessage());
        }
    }
}