package controladora;

import java.util.ArrayList;

import logica.entidades.*;
import logica.enumerados.*;
import logica.UtilesDeValidaciones;

public class ControladoraGestion {

//AGREGAR Profesor
	public void crearProfesor(String nombre, String ci, String direccion,
            String centroLaboral, String organismoCentro, float salario,
            CategoriaDocente categoriaDocente, CargoConsejo cargoConsejo,
            CategoriaCientifica categoriaCientifica) {

        FTC.getInstancia().crearProfesor(nombre, ci, direccion,
                centroLaboral, organismoCentro, salario, categoriaDocente,
                cargoConsejo, categoriaCientifica);
    }
//VALIDAR
	
	public boolean comprobarNuevo(String str){
		boolean valido=false;
		valido=UtilesDeValidaciones.getInstancia().validarNuevo(str, FTC.getInstancia().getProfesores());
		return valido;
	}
	
	public boolean validarEspacio(String str){
		boolean valido=false;
		valido=UtilesDeValidaciones.getInstancia().validarEspacio(str);
		return valido;
	}
	
	public boolean validarLetras(String str){
		boolean valido=false;
		valido=UtilesDeValidaciones.getInstancia().validarLetras(str);
		return valido;
	}
	
	public void crearEstudiante(String nombre, String ci, String direccion,String centroLaboral, String organismoCentro, AnnoAcademico annoAcademico){
        FTC.getInstancia().crearEstudiante(nombre, ci, direccion,centroLaboral, organismoCentro, annoAcademico);
    }
	
	//public boolean comprobarNuevo(String str){//no terminado
		//boolean valido=false;
		//valido=UtilesDeValidaciones.
		
		
		//return valido;
	//}
	public boolean comprobarNombreModificar(String nombre, String ci) {
	    return FTC.getInstancia().comprobarNombreModificar(nombre, ci);
	}
	
//ELIMINAR Profesor
	
	public void eliminarProfesor(String str){
		FTC.getInstancia().eliminarProfesor(str);
	}
	
	public ArrayList<Profesor> obtenerProfesores(){
		ArrayList<Profesor> profesores = FTC.getInstancia().getProfesores();
		return profesores;
	}
	
	public ArrayList<Estudiante> obtenerEstudiantes(){
		ArrayList<Estudiante> estudiantes = FTC.getInstancia().getEstudiantes();
		return estudiantes;
	}
	
//MODIFICAR Profesor
	public void modificarProfesor(String nombre, String ci,
	        String direccion, String centroLaboral, String organismoCentro,
	        float salario, CategoriaDocente categoriaDocente,
	        CargoConsejo cargoConsejo, CategoriaCientifica categoriaCientifica) {

	    FTC.getInstancia().modificarProfesor(nombre, ci, direccion,
	            centroLaboral, organismoCentro, salario, categoriaDocente,
	            cargoConsejo, categoriaCientifica);
	}
	
	
}

