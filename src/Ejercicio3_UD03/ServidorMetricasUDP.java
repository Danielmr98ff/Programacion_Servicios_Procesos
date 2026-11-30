package Ejercicio3_UD03;

import java.io.IOException;
import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.nio.charset.StandardCharsets;
import java.time.OffsetDateTime;

public class ServidorMetricasUDP {
        private static final int PUERTO = 7070;
        private static final int TAM_BUFFER = 1024;
        private static final long MB = 1024L * 1024L;

        public static void main(String[] args) {

            try (DatagramSocket socket = new DatagramSocket(PUERTO)) {
                System.out.println("Servidor UDP de métricas escuchando en el puerto " + PUERTO);

                byte[] buffer = new byte[TAM_BUFFER];

                while (true) {
                    DatagramPacket peticion = new DatagramPacket(buffer, buffer.length);
                    socket.receive(peticion);

                    String comando = new String(peticion.getData(), 0, peticion.getLength(),
                            StandardCharsets.UTF_8).trim().toUpperCase();

                    System.out.println("Petición de " + peticion.getAddress() + ":"
                            + peticion.getPort() + " -> " + comando);

                    String respuesta = procesarComando(comando);
                    byte[] datos = respuesta.getBytes(StandardCharsets.UTF_8);


                    DatagramPacket paqueteRespuesta = new DatagramPacket(
                            datos, datos.length, peticion.getAddress(), peticion.getPort());
                    socket.send(paqueteRespuesta);
                }
            } catch (IOException e) {
                System.err.println("Error en el servidor: " + e.getMessage());
            }
        }

        private static String procesarComando(String comando) {
            switch (comando) {
                case "TIME":
                    return OffsetDateTime.now().toString();
                case "RAM":
                    Runtime rt = Runtime.getRuntime();
                    long libre = rt.freeMemory();
                    long instalada = rt.totalMemory();
                    long maxima = rt.maxMemory();
                    return String.format(
                            "RAM libre=%d MB (%d bytes); instalada=%d MB (%d bytes); maxima=%d MB (%d bytes)",
                            libre / MB, libre, instalada / MB, instalada, maxima / MB, maxima);
                case "PING":
                    return "PONG";
                default:
                    return "ERROR: COMANDO_DESCONOCIDO";
            }
        }
    }

