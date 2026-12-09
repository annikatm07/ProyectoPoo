
package controladora;

import java.util.ArrayList;
import logica.entidades.FTC;
import logica.entidades.*;

public class ControladoraReporte4 {

    public ArrayList<Profesor> buscarProfesores(String nombre) {

        ArrayList<Profesor> encontrados = new ArrayList<Profesor>();

        for (int i = 0; i < FTC.getInstancia().getProfesores().size(); i++) {

            Profesor profesor = FTC.getInstancia().getProfesores().get(i);

            if (profesor.getNombre().equalsIgnoreCase(nombre)) {
                encontrados.add(profesor);
            }
        }

        return encontrados;
    }

    public ArrayList<PlanDocente> reportePorProfesor(Profesor profesor) {

        ArrayList<PlanDocente> planes = FTC.getInstancia().PlanDocentePorProfesor(profesor);

        return planes;
    }
}
