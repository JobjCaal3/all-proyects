package logica;

import persitencia.ControladoraPersistencia;

/**
 *
 * @author User
 */
public class ContrloladoraLogica {
    ControladoraPersistencia controlpersis = new ControladoraPersistencia();
    
    public void crearAlumno(Alumno alumno){
        controlpersis.crearAlumno(alumno);
    }
    
    public void eliminarAlumno(int id){
        controlpersis.eliminarAlumno(id);
    }
    
    public void editarAlumno(Alumno alumno){
        controlpersis.editarAlumno(alumno);
    }
}
