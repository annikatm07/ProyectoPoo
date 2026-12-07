package logica;

import logica.entidades.Estudiante;
import logica.entidades.FTC;

public class UtilesGestion {
	
	public Estudiante buscarEstudiante(String nombre){  //Interfaz manda un nombre y se revisa 
		Estudiante estudiante = null;
		for (int i=0; i< FTC.getInstancia().getEstudiantes().size();i++){
			Estudiante e=FTC.getInstancia().getEstudiantes().get(i);
			if(e.getNombre().equalsIgnoreCase(nombre)){
				estudiante = e;
				break;
			}
		}
		return estudiante; 
	}
}
