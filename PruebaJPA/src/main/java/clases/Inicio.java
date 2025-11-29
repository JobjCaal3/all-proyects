package clases;

import java.util.Date;
import logica.Alumno;
import logica.ContrloladoraLogica;

/**
 *
 * @author User
 */
public class Inicio {
    public static void main(String[] args) {
        ContrloladoraLogica CL = new ContrloladoraLogica();
         Alumno alu = new Alumno(1,"Juan", "juarez", new Date());
         CL.editarAlumno(alu);

    }
}
