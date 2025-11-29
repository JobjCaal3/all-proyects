/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package Clases;
import java.sql.*;
import Clases.Conexion; 
import javax.swing.JOptionPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.table.DefaultTableModel;
/**
 *
 * @author User
 */
public class CManipulacion {
    Conexion con = new Conexion(); 
    
    public void Consulta(JTable Tabla){
        
        Connection cn = Conexion.abrir(); 
        DefaultTableModel ModeloTabla = new DefaultTableModel();
        
        ModeloTabla.addColumn("IdEmpleado");
        ModeloTabla.addColumn("Nombre");
        ModeloTabla.addColumn("Apellidos");
        ModeloTabla.addColumn("Genero");
        ModeloTabla.addColumn("Puesto");
        ModeloTabla.addColumn("Salario");
        ModeloTabla.addColumn("Direccion");
        ModeloTabla.addColumn("Telefono");
        ModeloTabla.addColumn("Correo");
        
        try{
            PreparedStatement ps = cn.prepareStatement("SELECT * FROM tbempleados"); 
            ResultSet rs = ps.executeQuery();
            // Agregar filas con los datos recuperados
            while (rs.next()) {
                Object[] fila = new Object[9];
                fila[0] = rs.getInt("IdEmpleado");
                fila[1] = rs.getString("Nombre");
                fila[2] = rs.getString("Apellidos");
                fila[3] = rs.getString("Genero");
                fila[4] = rs.getString("Puesto");
                fila[5] = rs.getDouble("Salario");
                fila[6] = rs.getString("Direccion");
                fila[7] = rs.getString("Telefono");
                fila[8] = rs.getString("Correo");

                ModeloTabla.addRow(fila);
            }
            // Asigna el modelo de tabla al JTable
            Tabla.setModel(ModeloTabla);
            
        }catch(SQLException e){
            JOptionPane.showMessageDialog(null, "Erro: " + e.getMessage());
        }finally {
            Conexion.cerrar();
        }   
    }
    
    public void Consulta(JTable Tabla, String Columna, String Parametro){
        
        Connection cn = Conexion.abrir(); 
        DefaultTableModel ModeloTabla = new DefaultTableModel();
        
        ModeloTabla.addColumn("IdEmpleado");
        ModeloTabla.addColumn("Nombre");
        ModeloTabla.addColumn("Apellidos");
        ModeloTabla.addColumn("Genero");
        ModeloTabla.addColumn("Puesto");
        ModeloTabla.addColumn("Salario");
        ModeloTabla.addColumn("Direccion");
        ModeloTabla.addColumn("Telefono");
        ModeloTabla.addColumn("Correo");
        
        try{
            PreparedStatement ps = cn.prepareStatement("SELECT * FROM tbempleados where "+ Columna +" = LOWER ('" + Parametro + "')"); 
            ResultSet rs = ps.executeQuery();
            // Agregar filas con los datos recuperados
            while (rs.next()) {
                Object[] fila = new Object[9];
                fila[0] = rs.getInt("IdEmpleado");
                fila[1] = rs.getString("Nombre");
                fila[2] = rs.getString("Apellidos");
                fila[3] = rs.getString("Genero");
                fila[4] = rs.getString("Puesto");
                fila[5] = rs.getDouble("Salario");
                fila[6] = rs.getString("Direccion");
                fila[7] = rs.getString("Telefono");
                fila[8] = rs.getString("Correo");

                ModeloTabla.addRow(fila);
            }
            // Asigna el modelo de tabla al JTable
            Tabla.setModel(ModeloTabla);
            
        }catch(SQLException e){
            JOptionPane.showMessageDialog(null, "Erro: " + e.getMessage());
        }finally {
            Conexion.cerrar();
        }   
    }
    
    public void Seleccionar(JTable Tabla, JTextField Id, JTextField Nombre, JTextField Apellidos, JTextField Genero, 
                           JTextField Puesto, JTextField Salario, JTextField Direccion, JTextField Telefono, JTextField Correo){
       try{
            int fila = Tabla.getSelectedRow();
            if(fila >= 0){
                Id.setText((Tabla.getValueAt(fila, 0).toString()));
                Nombre.setText((Tabla.getValueAt(fila, 1).toString()));
                Apellidos.setText((Tabla.getValueAt(fila, 2).toString()));
                Genero.setText((Tabla.getValueAt(fila, 3).toString()));
                Puesto.setText((Tabla.getValueAt(fila, 4).toString()));
                Salario.setText((Tabla.getValueAt(fila, 5).toString()));
                Direccion.setText((Tabla.getValueAt(fila, 6).toString()));
                Telefono.setText((Tabla.getValueAt(fila, 7).toString()));
                Correo.setText((Tabla.getValueAt(fila, 8).toString()));
         }else{
                JOptionPane.showMessageDialog(null, "Fila no selecionada");
            }
        }catch(Exception e){
            JOptionPane.showMessageDialog(null, "Erro: " + e.getMessage());
        }    
    }

    public void InsertarDatos(JTextField Nombre, JTextField Apellidos, JTextField Genero, JTextField Puesto, 
                              JTextField Salario, JTextField Direccion, JTextField Telefono, JTextField Correo){
        
        Connection cn = Conexion.abrir();
        try{
            String DNombre = Nombre.getText();
            String DApellidos = Apellidos.getText(); 
            String DGenero = Genero.getText(); 
            String DPuesto = Puesto.getText();
            double DSalario = Integer.parseInt(Salario.getText()); 
            String DDireccion = Direccion.getText(); 
            String DTelefono = Telefono.getText(); 
            String DCorreo = Correo.getText(); 
            
            PreparedStatement ps = cn.prepareStatement("INSERT INTO tbempleados (Nombre,Apellidos,Genero,Puesto,Salario,Direccion,Telefono,Correo) values (?,?,?,?,?,?,?,?)");
            
            ps.setString(1, DNombre);
            ps.setString(2, DApellidos);
            ps.setString(3, DGenero);
            ps.setString(4, DPuesto);
            ps.setDouble(5, DSalario);
            ps.setString(6, DDireccion);
            ps.setString(7, DTelefono);
            ps.setString(8, DCorreo);
            ps.executeUpdate();
            JOptionPane.showMessageDialog(null, "Se han ingresado los datos correctamente");
        }catch(SQLException | NumberFormatException e) {
            JOptionPane.showMessageDialog(null, "Error: " + e.getMessage());
        } finally {
            Conexion.cerrar();
        }   
    }

    public void ActuliazarDatos(JTextField Id, JTextField Nombre, JTextField Apellidos, JTextField Genero, JTextField Puesto, 
                              JTextField Salario, JTextField Direccion, JTextField Telefono, JTextField Correo){
        Connection cn = Conexion.abrir();
        try{
            int DId = Integer.parseInt(Id.getText());
            String DNombre = Nombre.getText();
            String DApellidos = Apellidos.getText(); 
            String DGenero = Genero.getText(); 
            String DPuesto = Puesto.getText();
            double DSalario = Double.parseDouble(Salario.getText()); 
            String DDireccion = Direccion.getText(); 
            String DTelefono = Telefono.getText(); 
            String DCorreo = Correo.getText();
            
            PreparedStatement ps = cn.prepareStatement("UPDATE tbempleados SET Nombre = ?, Apellidos = ?, Genero = ?, Puesto = ?, Salario = ?, Direccion = ?, Telefono = ?, Correo = ? WHERE IdEmpleado = ?");
            ps.setString(1, DNombre);
            ps.setString(2, DApellidos);
            ps.setString(3, DGenero);
            ps.setString(4, DPuesto);
            ps.setDouble(5, DSalario);
            ps.setString(6, DDireccion);
            ps.setString(7, DTelefono);
            ps.setString(8, DCorreo);
             ps.setInt(9, DId);
            ps.executeUpdate();
            JOptionPane.showMessageDialog(null, "Se han actualizado los datos correctamente");
        }catch(SQLException e){
            JOptionPane.showMessageDialog(null, "Erro: " + e.getMessage());
        }finally {
            Conexion.cerrar();
        }   
    }
    
    public void EliminarDatos(JTextField ID){
        Connection cn = Conexion.abrir(); 
        try{
            int DId = Integer.parseInt(ID.getText());
            PreparedStatement ps = cn.prepareStatement("DELETE FROM tbempleados WHERE IdEmpleado = ?"); 
            ps.setInt(1, DId);
            ps.executeUpdate();
            
            JOptionPane.showMessageDialog(null, "Se elimino correctamente");
            
        }catch(SQLException e){
            JOptionPane.showMessageDialog(null, "Erro: " + e.getMessage());
        }finally {
            Conexion.cerrar();
        }   
        
    }
}
