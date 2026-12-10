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
			CategoriaCientifica categoriaCientifica,String id) {

		FTC.getInstancia().crearProfesor(nombre, ci, direccion,
				centroLaboral, organismoCentro, salario, categoriaDocente,
				cargoConsejo, categoriaCientifica,id);
	}
	//ESTUDIANTE
	public Estudiante buscarEstudiante(String id){  
		Estudiante estudiante = FTC.getInstancia().buscarEstudiante(id);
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
	//GRUPO
	public Grupo buscarGrupo(String id){  
		Grupo grupo = FTC.getInstancia().buscarGrupo(id);
		return grupo; 
	}
	
	public void crearGrupo(String nombre, AnnoAcademico anno, boolean grupoArrastre, ArrayList<Estudiante> estudiantes){
        FTC.getInstancia().crearGrupo(nombre, anno,grupoArrastre,estudiantes);
    }
	
	public ArrayList<Grupo> obtenerGrupos(){
		ArrayList<Grupo> grupos = FTC.getInstancia().getGrupos();
		return grupos;
	}
	
	public void modificarGrupo(String id,String nombre, AnnoAcademico anno, boolean grupoArrastre, ArrayList<Estudiante> estudiantes){
	    FTC.getInstancia().modificarGrupo(id,nombre, anno,grupoArrastre,estudiantes);
	}
	
	public void eliminarGrupo(String id){
		FTC.getInstancia().eliminarGrupo(id);
	}
	
	public ArrayList<Estudiante> obtenerEstudiantesSinGrupoAcademico() {
		ArrayList<Estudiante> disponibles = new ArrayList<Estudiante>();
        ArrayList<Estudiante> todos = obtenerEstudiantes();
	    for (Estudiante e : todos) {
	        boolean tieneGrupoAcademico = false;
	        for (Grupo g : obtenerGrupos()) {
	            if (!g.isGrupoDeArrastre()) {
	                if (g.getEstudiantes().contains(e)) {
	                    tieneGrupoAcademico = true;
	                    break;
	                }
	            }
	        }
	        if (!tieneGrupoAcademico) {
	            disponibles.add(e);
	        }
	    }
	    return disponibles;
	}
	
	public ArrayList<Estudiante> obtenerEstudiantesSinGrupoArrastre() {
		ArrayList<Estudiante> disponibles = new ArrayList<Estudiante>();
        ArrayList<Estudiante> todos = obtenerEstudiantes();
	    for (Estudiante e : todos) {
	        boolean tieneGrupoArrastre = false;
	        for (Grupo g : obtenerGrupos()) {
	            if (g.isGrupoDeArrastre()) {
	                if (g.getEstudiantes().contains(e)) {
	                	tieneGrupoArrastre = true;
	                    break;
	                }
	            }
	        }
	        if (!tieneGrupoArrastre) {
	            disponibles.add(e);
	        }
	    }
	    return disponibles;
	}
	
	//EVALUACION
	public Evaluacion buscarEvaluacion(Estudiante e,String id){  
		Evaluacion evaluacion = FTC.getInstancia().buscarEstudiante(e.getId()).buscarEvaluacion(id);
		return evaluacion; 
	}
    
	public void crearEvaluacion(Estudiante e,Nota nota1, Nota nota2, EstadoAsignatura estadoAsignatura, Asignatura asignatura){
        FTC.getInstancia().buscarEstudiante(e.getId()).crearEvaluacion(nota1, nota2, estadoAsignatura, asignatura);;
    }
	
	public ArrayList<Evaluacion> obtenerEvaluaciones(Estudiante e){
		ArrayList<Evaluacion> evaluaciones = FTC.getInstancia().buscarEstudiante(e.getId()).getEvaluaciones();
		return evaluaciones;
	}
	
	public void modificarEvaluacion(Estudiante e,String id,Nota nota1, Nota nota2, EstadoAsignatura estadoAsignatura, Asignatura asignatura){
	    FTC.getInstancia().buscarEstudiante(e.getId()).modificarEvaluacion(id, nota1, nota2, estadoAsignatura, asignatura);;
	}

	public void eliminarEvaluacion(Estudiante e,String id){
		FTC.getInstancia().buscarEstudiante(e.getId()).eliminarEvaluacion(id);;
	}	
	
	//PLAN DOCENTE
	
	public PlanDocente buscarPlanDocente(String id){  
		PlanDocente planDocente = FTC.getInstancia().buscarPlanDocente(id);
		return planDocente; 
	}

	public void crearPlanDocente(Semestre semestre, Profesor profesor, Asignatura asignatura, Grupo grupo){
		FTC.getInstancia().crearPlanDocente(semestre, profesor, asignatura, grupo);
	}

	public ArrayList<PlanDocente> obtenerPlanesDocentes(){
		ArrayList<PlanDocente> planesDocentes = FTC.getInstancia().getPlanesDocentes();
		return planesDocentes;
	}

	public void modificarPlanDocente(String id,Semestre semestre, Profesor profesor, Asignatura asignatura, Grupo grupo){
		FTC.getInstancia().modificarPlanDocente(id,semestre, profesor, asignatura, grupo);
	}

	public void eliminarPlanDocente(String id){
		FTC.getInstancia().eliminarPlanDocente(id);
	}
	
//VALIDAR
	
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
			CargoConsejo cargoConsejo, CategoriaCientifica categoriaCientifica, String id) {

		FTC.getInstancia().modificarProfesor(nombre, ci, direccion,
				centroLaboral, organismoCentro, salario, categoriaDocente,
				cargoConsejo, categoriaCientifica, id);
	}

	//AGREGAR NoDocente
	public void crearNoDocente(String nombre, String ci, String direccion, AreaLaboral areaLaboral, float salario, String id) {


		FTC.getInstancia().crearNoDocente(nombre, ci, direccion,  areaLaboral, salario, id);
	}
	// BUSCAR NO DOCENTE POR ID

	public NoDocente buscarNoDocente(String id) {
		NoDocente noDocente = null;

		noDocente = FTC.getInstancia().buscarNoDocente(id);

		return noDocente;
	}

	//ELIMINAR NoDocente

	public void eliminarNoDocente(String str){
		FTC.getInstancia().eliminarNoDocente(str);
	}

	public ArrayList<NoDocente> obtenerNoDocente(){
		ArrayList<NoDocente> noDocente = FTC.getInstancia().getNoDocentes();
		return noDocente;
	}

	// MODIFICAR NO DOCENTE

	public void modificarNoDocente(String nombre, String ci, String direccion,
			AreaLaboral areaLaboral, float salario, String id) {

		FTC.getInstancia().modificarNoDocente(nombre, ci, direccion,
				areaLaboral, salario, id);
	}

	// VALIDAR ID DE PROFESOR

	public boolean validarIdProfesor(String id) {
		boolean valido = true;

		if (FTC.getInstancia().existeIdProfesor(id)) {
			valido = false;
		}

		return valido;
	}

	// VALIDAR ID DE NO DOCENTE

	public boolean validarIdNoDocente(String id) {
		boolean valido = true;

		if (FTC.getInstancia().existeIdNoDocente(id)) {
			valido = false;
		}

		return valido;
	}

	// VALIDAR 11 DIG CARNET
	public boolean validarCarnet(String ci) {

		boolean valido = true;

		if (UtilesDeValidaciones.getInstancia().validarCarnet(ci) == false) {
			valido = false;
		}

		return valido;
	}
	// AGREGAR PLAN DE ESTUDIO

	public void crearPlanEstudio(String id, String nombre) {
	    FTC.getInstancia().crearPlanEstudio(id, nombre);
	}

	// BUSCAR PLAN DE ESTUDIO POR ID

	public PlanEstudio buscarPlanEstudio(String id) {
	    PlanEstudio plan = null;

	    plan = FTC.getInstancia().buscarPlanEstudio(id);

	    return plan;
	}

	// OBTENER PLANES DE ESTUDIO

	public ArrayList<PlanEstudio> obtenerPlanesEstudio() {
	    ArrayList<PlanEstudio> planes = FTC.getInstancia().getPlanEstudio();

	    return planes;
	}

	// MODIFICAR PLAN DE ESTUDIO

	public void modificarPlanEstudio(String id, String nombre) {
	    FTC.getInstancia().modificarPlanEstudio(id, nombre);
	}

	// ELIMINAR PLAN DE ESTUDIO

	public void eliminarPlanEstudio(String id) {
	    FTC.getInstancia().eliminarPlanEstudio(id);
	}

	// VALIDAR ID DE PLAN DE ESTUDIO

	public boolean validarIdPlanEstudio(String id) {
	    boolean valido = true;

	    if (FTC.getInstancia().existeIdPlanEstudio(id)) {
	        valido = false;
	    }

	    return valido;
	}
	// OBTENER ASIGNATURAS

	public ArrayList<Asignatura> obtenerAsignaturas() {
	    ArrayList<Asignatura> asignaturas = FTC.getInstancia().getAsignaturas();
	    return asignaturas;
	}
	// CREAR ASIGNATURA

	public void crearAsignatura(String nombre, AnnoAcademico anno,
	        Semestre semestre, int horasClase, String id) {

	    FTC.getInstancia().crearAsignatura(nombre, anno, semestre, horasClase, id);
	}

	// BUSCAR ASIGNATURA

	public Asignatura buscarAsignatura(String id) {

	    Asignatura asignatura = null;

	    asignatura = FTC.getInstancia().buscarAsignatura(id);

	    return asignatura;
	}

	// VALIDAR ID DE ASIGNATURA

	public boolean validarIdAsignatura(String id) {

	    boolean valido = true;

	    if (FTC.getInstancia().existeIdAsignatura(id)) {
	        valido = false;
	    }

	    return valido;
	}

	// MODIFICAR ASIGNATURA

	public void modificarAsignatura(String nombre, AnnoAcademico anno,
	        Semestre semestre, int horasClase, String id) {

	    FTC.getInstancia().modificarAsignatura(nombre, anno, semestre, horasClase, id);
	}

	// ELIMINAR ASIGNATURA

	public void eliminarAsignatura(String id) {

	    FTC.getInstancia().eliminarAsignatura(id);
	}
	// VALIDAR NUMEROS

	public boolean validarNumeros(String texto) {

	    boolean valido = true;

	    if (UtilesDeValidaciones.getInstancia().validarNumeros(texto) == false) {
	        valido = false;
	    }

	    return valido;
	}


}

