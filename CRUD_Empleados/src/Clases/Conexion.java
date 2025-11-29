/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package Clases;
import java.sql.*;
/**
 *
 * @author User
 */
public class Conexion {
    private static Connection conexion;
    
    public static Connection abrir(){
       try{
           if(conexion == null || conexion.isClosed()){
               conexion = DriverManager.getConnection("jdbc:mysql://localhost/dboficina?serverTimezone=UTC", "root", "12Eliu34.");
           }
       }catch(SQLException e){
           System.out.println("Error al abrir la conexión a la base de datos: " + e.getMessage());
       }
        return conexion;
    }
    
    public static void cerrar(){
        if (conexion != null) {
            try {
                conexion.close();
            } catch (SQLException e) {
                System.out.println("Error al cerrar la conexión a la base de datos: " + e.getMessage());
            }
        }
        
    }
}
