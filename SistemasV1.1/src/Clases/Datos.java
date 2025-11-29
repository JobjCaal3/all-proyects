package Clases;

public class Datos {
    //variables privadas 
    private int maxUsu = 50;
    private int contador = 0; 
    //arreglo para almacenar la informacion 
    Usuario misUsuarios[] = new Usuario[maxUsu];    
    
    //Constructor 
    public Datos(){  
    //instancia a la clase usuario 
    Usuario miUsuario; 
    miUsuario = new Usuario("Jose", "Jose", "Veliz", "123", 1);
    misUsuarios[contador] = miUsuario;
    contador ++;
    miUsuario = new Usuario("Marvin", "Marvin", "Veliz", "123", 2);
    misUsuarios[contador] = miUsuario;
    contador++;
    }

    //generar un metodo para validar al usuario
    public boolean validarUsuario(String Usuario, String Clave) {
            for(int i = 0; i<contador; i++){
                if(misUsuarios[i].getIdUsuario().equals(Usuario) && misUsuarios[i].getClave().equals(Clave)){
                    return true;
                }
            }
            return false;
            
    }
    
    //Metodo para control del numero de usuarios
    public int numeroUsuarios(){
        return contador;
    }
    
    //Metodo para mostrar los registros 
    public Usuario[] getUsuario(){
        return misUsuarios;
    }
            
}
