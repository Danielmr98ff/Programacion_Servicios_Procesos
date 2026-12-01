package Ejercicio4_UD03;


import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.ServerSocket;
import java.net.Socket;
import java.security.SecureRandom;

public class ServidorClavesTCP {

    private static final int PUERTO = 5100;
    private static final String CARACTERES =
            "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789";
    private static final SecureRandom RANDOM = new SecureRandom();

    public static void main(String[] args) {
        try (ServerSocket servidor = new ServerSocket(PUERTO)) {
            System.out.println("ServidorClavesTCP escuchando en el puerto " + PUERTO + "...");


            while (true) {
                try (Socket cliente = servidor.accept()) {
                    System.out.println("Cliente conectado desde "
                            + cliente.getInetAddress().getHostAddress());
                    atenderCliente(cliente);
                    System.out.println("Cliente desconectado.");
                } catch (IOException e) {
                    System.err.println("Error con el cliente: " + e.getMessage());
                }
            }
        } catch (IOException e) {
            System.err.println("No se pudo iniciar el servidor: " + e.getMessage());
        }
    }

    private static void atenderCliente(Socket cliente) throws IOException {
        BufferedReader entrada = new BufferedReader(new InputStreamReader(cliente.getInputStream()));
        PrintWriter salida = new PrintWriter(cliente.getOutputStream(), true);

        String linea;
        while ((linea = entrada.readLine()) != null) {
            String comando = linea.trim();

            if (comando.equalsIgnoreCase("FIN")) {
                salida.println("ADIOS");
                break;
            }

            String respuesta;
            if (comando.toUpperCase().startsWith("EVALUAR")) {

                String password = comando.length() > 8 ? linea.substring(linea.indexOf(' ') + 1) : "";
                respuesta = evaluar(password);
            } else if (comando.toUpperCase().startsWith("GENERAR")) {
                String parametro = comando.length() > 7 ? comando.substring(7).trim() : "";
                respuesta = generar(parametro);
            } else {
                respuesta = "ERROR_COMANDO";
            }
            salida.println(respuesta);
        }
    }

    private static String evaluar(String password) {
        boolean mayuscula = false, minuscula = false, digito = false;
        for (char c : password.toCharArray()) {
            if (Character.isUpperCase(c)) mayuscula = true;
            else if (Character.isLowerCase(c)) minuscula = true;
            else if (Character.isDigit(c)) digito = true;
        }

        if (password.length() >= 8 && mayuscula && minuscula && digito) {
            return "FUERTE";
        } else if (password.length() >= 6) {
            return "MEDIA";
        }
        return "DEBIL";
    }

    private static String generar(String parametro) {
        int longitud;
        try {
            longitud = Integer.parseInt(parametro);
        } catch (NumberFormatException e) {
            return "ERROR_PARAMETRO";
        }
        if (longitud < 8 || longitud > 32) {
            return "ERROR_PARAMETRO";
        }

        StringBuilder sb = new StringBuilder(longitud);
        for (int i = 0; i < longitud; i++) {
            sb.append(CARACTERES.charAt(RANDOM.nextInt(CARACTERES.length())));
        }
        return sb.toString();
    }
}

