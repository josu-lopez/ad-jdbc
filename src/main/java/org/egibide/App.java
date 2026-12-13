package org.egibide;

import java.sql.*;

/**
 * Hello world!
 *
 */
public class App 
{
    public static void main(String[] args) {
        try {
            // Cargar el driver
            Class.forName("org.sqlite.JDBC");

            // Establecer la conexión con la BBDD
            Connection con = DriverManager.getConnection("jdbc:sqlite:db/db.sqlite");

            // Preparación de la consulta
            Statement stmt = con.createStatement();
            ResultSet rs = stmt.executeQuery("SELECT * FROM DEPARTAMENTOS");

            // Recorremos el resultado
            while (rs.next()) {
                System.out.println(rs.getInt("DEPT_NO") + " " +
                        rs.getString("DNOMBRE") + " " +
                        rs.getString("LOC"));
            }

            // Cerramos todos los recursos utilizados
            rs.close();
            stmt.close();
            con.close();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        } catch (ClassNotFoundException e) {
            throw new RuntimeException(e);
        }
    }
}
