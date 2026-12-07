package controladora;

import java.util.ArrayList;

import logica.entidades.*;
import logica.enumerados.*;
import logica.UtilesDeValidaciones;

public class ControladoraGestion {


	public void crearProfesor(String nombre, String ci, String direccion,
            String centroLaboral, String organismoCentro, float salario,
            CategoriaDocente categoriaDocente, CargoConsejo cargoConsejo,
            CategoriaCientifica categoriaCientifica) {

        FTC.getInstancia().crearProfesor(nombre, ci, direccion,
                centroLaboral, organismoCentro, salario, categoriaDocente,
                cargoConsejo, categoriaCientifica);
    }
	
	public void crearEstudiante(String nombre, String ci, String direccion,String centroLaboral, String organismoCentro, AnnoAcademico annoAcademico){
        FTC.getInstancia().crearEstudiante(nombre, ci, direccion,centroLaboral, organismoCentro, annoAcademico);
    }
	
	//public boolean comprobarNuevo(String str){//no terminado
		//boolean valido=false;
		//valido=UtilesDeValidaciones.
		
		
		//return valido;
	//}
	
	public ArrayList<Profesor> obtenerProfesores(){
		ArrayList<Profesor> profesores = FTC.getInstancia().getProfesores();
		return profesores;
	}
	
	public ArrayList<Estudiante> obtenerEstudiantes(){
		ArrayList<Estudiante> estudiantes = FTC.getInstancia().getEstudiantes();
		return estudiantes;
	}
	
}

