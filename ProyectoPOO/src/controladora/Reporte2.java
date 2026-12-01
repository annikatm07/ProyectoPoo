package controladora;
import java.util.ArrayList;

import logica.entidades.*;

public class Reporte2 {
	public Profesor buscarProfesor(String nombre, FTC ftc){
		Profesor profesor = null;
		for (int i=0; i< ftc.getProfesores().size();i++){
			Profesor p=ftc.getProfesores().get(i);
			if(p.getNombre().equalsIgnoreCase(nombre)){
				profesor= p;
				break;
			}
		}
		return profesor; 
	}

}

//blabla