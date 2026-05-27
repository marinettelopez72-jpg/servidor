package test;

import java.sql.Connection;
import java.sql.DriverManager;

public class testServidor {

    public static void main(String[] args) {

        try {
            Connection con = DriverManager.getConnection(
                    "jdbc:postgresql://172.31.118.11:5432/empresa",
                    "usuario",
                    "user12345"
            );

            System.out.println("Conectado a la base de datos");

            con.close();

        } catch (Exception e) {
            System.out.println("Error de conexión: " + e.getMessage());
        }
    }
}