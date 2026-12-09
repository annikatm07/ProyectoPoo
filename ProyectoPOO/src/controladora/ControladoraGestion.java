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
	//Estudiante
	public Estudiante buscarEstudiante(String nombre){  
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

	public void crearEstudiante(String nombre, String ci, String direccion,String centroLaboral, String organismoCentro, AnnoAcademico annoAcademico){
        FTC.getInstancia().crearEstudiante(nombre, ci, direccion,centroLaboral, organismoCentro, annoAcademico);
    }
	
	public ArrayList<Estudiante> obtenerEstudiantes(){
		ArrayList<Estudiante> estudiantes = FTC.getInstancia().getEstudiantes();
		return estudiantes;
	}
	
	public void modificarEstudiante(String id, String nombre, String ci, String direccion,String centroLaboral, String organismoCentro, AnnoAcademico annoAcademico){
	    FTC.getInstancia().modificarEstudiante(id,nombre, ci, direccion, centroLaboral, organismoCentro, annoAcademico);
	}

	
	public boolean comprobarCiModificarEstudiante(String ci, String id) {
	    return FTC.getInstancia().comprobarCiModificarEstudiante(ci, id);
	}
	
	public void eliminarEstudiante(String id){
		FTC.getInstancia().eliminarEstudiante(id);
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

