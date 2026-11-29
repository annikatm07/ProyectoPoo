package logica;

import java.util.ArrayList;
import logica.entidades.*;

public class PlanDocProfesor{

	public ArrayList<PlanDocente> PlanDocentePorProfesor (Profesor profesor, FTC ftc) {
		ArrayList<PlanDocente>pD= new ArrayList<PlanDocente>();
		for(int i=0; i<ftc.getPlanesDocentes().size(); i++){
			if(ftc.getPlanesDocentes().get(i).getProfesor()==profesor){
				pD.add(ftc.getPlanesDocentes().get(i));	
			}
		}

		return pD;
	}
}
