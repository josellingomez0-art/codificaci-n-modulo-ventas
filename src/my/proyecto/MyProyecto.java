/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package my.proyecto;

/**
 *
 * @author LAPTOP
 */import java.sql.*;
import java.util.logging.Level;
import java.util.logging.Logger;

public class MyProyecto {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
    
        String usuario= "root";
        String password="";
        String url="jdbc:mysql://localhost:3306/bd_myn.";
        Connection conexion;
        Statement statement;
        ResultSet rs;
        
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
         } catch (ClassNotFoundException ex) {
          Logger.getLogger(MyProyecto.class.getName()).log(Level.SEVERE, null, ex);

         }
        
        try {
            conexion = DriverManager.getConnection(url,usuario,password);
            statement = conexion.createStatement();
            
            //Insercion de datos
             
            //statement.execute("INSERT INTO VENTAS(id_venta,fecha,total) VALUES(2526,'2016-06-8',28000)");
            System.out.println("");
            rs= statement.executeQuery("SELECT * FROM VENTAS");
            while(rs.next()){
                System.out.println(rs.getInt("id_usuario"));
            }
            
            //actualizacion de datos
            
            statement.execute("UPDATE `ventas` SET `id_venta` = 1920, `fecha` = '2026-04-18 07:22:06' WHERE `ventas`.`id_venta` = 18;");
            System.out.println("");
            rs= statement.executeQuery("SELECT * FROM VENTAS");
            rs.next();
            do{
                System.out.println(rs.getInt("id_usuario"));
            }while(rs.next());
            
            //eliminacion de datos
            
             statement.execute("DELETE FROM ventas WHERE `ventas`.`id_venta` = 2525");
            System.out.println("");
            rs= statement.executeQuery("SELECT * FROM VENTAS");
            rs.next();
            do{
                System.out.println(rs.getInt("id_usuario"));
            }while(rs.next());
            
        } catch (SQLException ex) {
            Logger.getLogger(MyProyecto.class.getName()).log(Level.SEVERE, null, ex);
        }
    }
 }