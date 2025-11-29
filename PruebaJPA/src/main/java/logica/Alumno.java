package logica;

import java.io.Serializable;
import java.util.Date;
import javax.persistence.*;

/**
 */
@Entity
public class Alumno implements Serializable {
    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE)
    private int id;
    @Basic
    private String nombre; 
    private String Apellido;
    @Temporal(TemporalType.DATE)
    private Date fecha;

    public Alumno() {
    }

    public Alumno(String nombre, String Apellido, Date fecha) {
        //this.id = id;
        this.nombre = nombre;
        this.Apellido = Apellido;
        this.fecha = fecha;
    }

    public Alumno(int id, String nombre, String Apellido, Date fecha) {
        this.id = id;
        this.nombre = nombre;
        this.Apellido = Apellido;
        this.fecha = fecha;
    }
    
    
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getApellido() {
        return Apellido;
    }

    public void setApellido(String Apellido) {
        this.Apellido = Apellido;
    }

    public Date getFecha() {
        return fecha;
    }

    public void setFecha(Date fecha) {
        this.fecha = fecha;
    }
    
    
}
