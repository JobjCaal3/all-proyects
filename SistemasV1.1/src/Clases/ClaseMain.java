package Clases;

import Formularios.frmLogin;


public class ClaseMain {

    
    public static void main(String[] args) {
        
        //instancia a la clase datos 
        Datos misDatos = new Datos();
        
        // instancia para conectarse al formulario login 
        frmLogin login = new frmLogin();
        login.setDatos(misDatos);
        login.setLocationRelativeTo(null);
        login.setVisible(true);
    }
    
}
