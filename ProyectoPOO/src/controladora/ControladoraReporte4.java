package controladora;
import java.util.ArrayList;
import logica.entidades.FTC;
import logica.entidades.*;

public class ControladoraReporte4 {
	public Profesor buscarProfesor(String nombre){  //Interfaz manda un nombre y se revisa ese profesor
		Profesor profesor = null;
		for (int i=0; i< FTC.getInstancia().getProfesores().size();i++){
			Profesor p=FTC.getInstancia().getProfesores().get(i);
			if(p.getNombre().equalsIgnoreCase(nombre)){
				profesor= p;
				break;
			}
		}
		return profesor; 
	}
public ArrayList<PlanDocente>reportePorProfesor(String nombre){  //Si el profesor existe se manda el nombre 
	ArrayList<PlanDocente>planes= null;                                   //a logica y devuelve su plan docente
	Profesor profesor= buscarProfesor(nombre);
	if(profesor!=null){
		planes= FTC.getInstancia().PlanDocentePorProfesor(profesor);
	}
	
	return planes;
	
}

	
	
	
}

