package entidades;

import java.sql.*;

public class controller {

    private Connection conectar() throws Exception {
        return DriverManager.getConnection(
                "jdbc:postgresql://172.31.118.11:5432/empresa",
                "usuario",
                "user12345"
        );
    }

    // ✔ BUSCAR POR ID (CLAVE)
    public String buscarPorId(int clave) {

        try {

            Connection con = conectar();

            String sql = "SELECT * FROM empleados WHERE clave = ?";

            PreparedStatement ps = con.prepareStatement(sql);
            ps.setInt(1, clave);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {

                return "Clave: " + rs.getInt("clave") + "\n" +
                        "Nombre: " + rs.getString("nombre") + "\n" +
                        "Cargo: " + rs.getString("cargo") + "\n" +
                        "Correo: " + rs.getString("correo") + "\n" +
                        "Sueldo: " + rs.getDouble("sueldo");
            }

            return "No encontrado";

        } catch (Exception e) {
            return "Error: " + e.getMessage();
        }
    }
}