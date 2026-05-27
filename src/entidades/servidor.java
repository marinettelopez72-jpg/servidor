package entidades;

import java.io.*;
import java.net.ServerSocket;
import java.net.Socket;

public class servidor {

    public static void main(String[] args) {

        try {

            ServerSocket server = new ServerSocket(5000);

            System.out.println("Servidor iniciado...");

            controller c = new controller();

            while (true) {

                Socket cliente = server.accept();

                BufferedReader entrada = new BufferedReader(
                        new InputStreamReader(cliente.getInputStream())
                );

                PrintWriter salida = new PrintWriter(
                        cliente.getOutputStream(), true
                );

                String msg = entrada.readLine();

                if (msg.startsWith("BUSCAR")) {

                    int clave = Integer.parseInt(msg.split(",")[1]);

                    salida.println(c.buscarPorId(clave));
                }

                cliente.close();
            }

        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}