package controladora;
import logica.entidades.FTC;
import logica.entidades.Profesor;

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

