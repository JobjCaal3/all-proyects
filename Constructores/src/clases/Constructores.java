package clases;

public class Constructores {

    //varibles privadas
    private static String usuario; 
    private static String clave;
    //constructor sin parametros
    public Constructores() {
        
    }
    //constructor con parametros
    public Constructores(String Usuario, String Clave ) {
        this.usuario = Usuario;
        this.clave = Clave;
    }
    //Metodos get
     public String getUsuario() {
        return usuario;
    }

    public String getClave() {
        return clave;
    }
    //Metodos set
    public void setUsuario(String usuario) {
        Constructores.usuario = usuario;
    }

    public void setClave(String clave) {
        Constructores.clave = clave;
    }
   //metodo para validar usuario y contraseña
    public boolean acceso(String usuario , String clave){
        boolean r = true;
        if(usuario.equals("jose") && clave.equals("123")){
            return r;
        }else{
            return false;
        }
        
    }
    
    
}
