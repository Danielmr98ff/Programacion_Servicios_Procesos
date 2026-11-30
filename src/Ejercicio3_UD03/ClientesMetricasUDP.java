package Ejercicio3_UD03;


import java.io.IOException;
import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetAddress;
import java.net.SocketTimeoutException;
import java.nio.charset.StandardCharsets;
import java.util.Scanner;

public class ClientesMetricasUDP {

        private static final String HOST = "127.0.0.1";
        private static final int PUERTO = 7070;
        private static final int TIMEOUT_MS = 3000;
        private static final int TAM_BUFFER = 1024;

        public static void main(String[] args) {

            try (DatagramSocket socket = new DatagramSocket();
                 Scanner teclado = new Scanner(System.in)) {

                socket.setSoTimeout(TIMEOUT_MS);
                InetAddress destino = InetAddress.getByName(HOST);

                System.out.println("Cliente UDP de métricas. Servidor: " + HOST + ":" + PUERTO);
                System.out.println("Comandos: TIME, RAM, PING, SALIR");

                while (true) {
                    System.out.print("Comando> ");
                    if (!teclado.hasNextLine()) {
                        break;
                    }
                    String comando = teclado.nextLine().trim().toUpperCase();

                    if (comando.isEmpty()) {
                        continue;
                    }
                    if (comando.equals("SALIR")) {
                        break;
                    }


                    byte[] datos = comando.getBytes(StandardCharsets.UTF_8);
                    DatagramPacket peticion = new DatagramPacket(datos, datos.length, destino, PUERTO);
                    socket.send(peticion);


                    byte[] buffer = new byte[TAM_BUFFER];
                    DatagramPacket respuesta = new DatagramPacket(buffer, buffer.length);
                    try {
                        socket.receive(respuesta);
                        String texto = new String(respuesta.getData(), 0, respuesta.getLength(),
                                StandardCharsets.UTF_8);
                        System.out.println("Respuesta: " + texto);
                    } catch (SocketTimeoutException e) {
                        System.out.println("Error: Paquete UDP perdido o servidor inalcanzable");
                    }
                }
            } catch (IOException e) {
                System.err.println("Error en el cliente: " + e.getMessage());
            }
        }
    }

