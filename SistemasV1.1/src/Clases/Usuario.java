package Clases;

public class Usuario {
    //variables privadas 
    private String idUsuario, nombres, apellido, clave ;
    private int perfil;
    //constructor sin parametros 
    public Usuario() {
    }
    //constructor con parametros 
    public Usuario(String idUsuario, String nombres, String apellido, String clave, int perfil) {
        this.idUsuario = idUsuario;
        this.nombres = nombres;
        this.apellido = apellido;
        this.clave = clave;
        this.perfil = perfil;
    }
    //metodos get
    public String getIdUsuario() {
        return idUsuario;
    }

    public String getNombres() {
        return nombres;
    }

    public String getApellido() {
        return apellido;
    }

    public String getClave() {
        return clave;
    }

    public int getPerfil() {
        return perfil;
    }
    //Metodos set

    public void setIdUsuario(String idUsuario) {
        this.idUsuario = idUsuario;
    }

    public void setNombres(String nombres) {
        this.nombres = nombres;
    }

    public void setApellido(String apellido) {
        this.apellido = apellido;
    }

    public void setClave(String clave) {
        this.clave = clave;
    }

    public void setPerfil(int perfil) {
        this.perfil = perfil;
    }
    
    
}
