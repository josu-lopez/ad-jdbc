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

            // Actividad 1
            System.out.println("ACTIVIDAD 1");
            actividad1(con);
            System.out.println("-----------");

            // Actividad 2
            System.out.println("ACTIVIDAD 2A");
            actividad2a(con);
            System.out.println("------------");

            System.out.println("ACTIVIDAD 2B");
            actividad2b(con);
            System.out.println("------------");

            System.out.println("ACTIVIDAD 2C");
            actividad2c(con, args);
            System.out.println("------------");

            // Cerramos la conexión
            con.close();
        } catch (SQLException e) {
            System.err.println("Error SQL: " + e.getMessage());
        } catch (ClassNotFoundException e) {
            throw new RuntimeException(e);
        }
    }

    private static void actividad1(Connection con) throws SQLException {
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
    }

    private static void actividad2a(Connection con) throws SQLException {
        // Preparación de la consulta
        Statement stmt = con.createStatement();
        ResultSet rs = stmt.executeQuery("SELECT APELLIDO, OFICIO, SALARIO FROM EMPLEADOS WHERE DEPT_NO=10");

        // Recorremos el resultado
        while (rs.next()) {
            System.out.println(rs.getString("APELLIDO") + " " +
                    rs.getString("OFICIO") + " " +
                    rs.getFloat("SALARIO"));
        }

        // Cerramos todos los recursos utilizados
        rs.close();
        stmt.close();
    }

    private static void actividad2b(Connection con) throws SQLException {
        // Preparación de la consulta
        Statement stmt = con.createStatement();
        ResultSet rs = stmt.executeQuery("SELECT EMP_NO, APELLIDO, SALARIO FROM EMPLEADOS WHERE SALARIO=(SELECT MAX(SALARIO) FROM EMPLEADOS) LIMIT 1");

        // Recorremos el resultado
        int empNo = 0;
        String apellido = "";
        float salario = 0.0f;

        while (rs.next()) {
            empNo = rs.getInt("EMP_NO");
            apellido = rs.getString("APELLIDO");
            salario = rs.getFloat("SALARIO");
            System.out.println(empNo + " " +
                    apellido + " " +
                    salario);
        }

        // Actualizamos el salario
        int resul = stmt.executeUpdate("UPDATE EMPLEADOS SET SALARIO = " + salario*1.1f + " WHERE EMP_NO=" + empNo);
        if (resul != 1) {
            throw new SQLException("Error al ejecutar el UPDATE");
        }

        // Volvemos a mostrar al empleado
        ResultSet rs2 = stmt.executeQuery("SELECT EMP_NO, APELLIDO, SALARIO FROM EMPLEADOS WHERE SALARIO=(SELECT MAX(SALARIO) FROM EMPLEADOS) LIMIT 1");

        // Recorremos el resultado

        while (rs2.next()) {
            empNo = rs.getInt("EMP_NO");
            apellido = rs.getString("APELLIDO");
            salario = rs.getFloat("SALARIO");
            System.out.println(empNo + " " +
                    apellido + " " +
                    salario);
        }

        // Cerramos todos los recursos utilizados
        rs.close();
        rs2.close();
        stmt.close();
    }

    private static void actividad2c(Connection con, String[] args) throws SQLException {
        // Preparación de la consulta
        if (args.length != 1) {
            System.err.println("Error en los argumentos, es necesario indicar un único apellido");
        } else {
            System.out.println(args[0]);
            Statement stmt = con.createStatement();
            ResultSet rs = stmt.executeQuery("SELECT EMP_NO, APELLIDO, SALARIO FROM EMPLEADOS WHERE APELLIDO=\"" + args[0] + "\"");

            // Recorremos el resultado
            int empNo = 0;
            String apellido = "";
            float salario = 0.0f;

            while (rs.next()) {
                empNo = rs.getInt("EMP_NO");
                apellido = rs.getString("APELLIDO");
                salario = rs.getFloat("SALARIO");
                System.out.println(empNo + " " +
                        apellido + " " +
                        salario);
            }

            // Actualizamos el salario
            int resul = stmt.executeUpdate("UPDATE EMPLEADOS SET SALARIO = " + salario * 1.1f + " WHERE APELLIDO=\"" + args[0] + "\"");
            System.out.println("Número de lineas modificadas: " + resul);

            // Volvemos a mostrar al empleado
            ResultSet rs2 = stmt.executeQuery("SELECT EMP_NO, APELLIDO, SALARIO FROM EMPLEADOS WHERE APELLIDO=\"" + args[0] + "\"");

            // Recorremos el resultado

            while (rs2.next()) {
                empNo = rs.getInt("EMP_NO");
                apellido = rs.getString("APELLIDO");
                salario = rs.getFloat("SALARIO");
                System.out.println(empNo + " " +
                        apellido + " " +
                        salario);
            }

            // Cerramos todos los recursos utilizados
            rs.close();
            rs2.close();
            stmt.close();
        }
    }
}
