package logica.entidades;
import java.util.ArrayList;

import logica.enumerados.CargoConsejo;
import logica.enumerados.CategoriaCientifica;
import logica.enumerados.CategoriaDocente;

public class FTC {
	private ArrayList<Grupo> grupos;
	private ArrayList<Estudiante>estudiantes;
	private ArrayList<Profesor>profesores;
	private ArrayList<NoDocente>noDocentes;
	private ArrayList<PlanDocente>planesDocentes;
	private PlanEstudio planEstudio;
	public FTC(){
		planesDocentes= new ArrayList<PlanDocente>();
		noDocentes= new ArrayList<NoDocente>();
		profesores= new ArrayList<Profesor>();
		estudiantes= new ArrayList<Estudiante>();
		grupos= new ArrayList<Grupo>();
	}
	
	
	public ArrayList<Grupo> getGrupos() {
		return grupos;
	}
	public void setGrupos(ArrayList<Grupo> grupos) {
		this.grupos = grupos;
	}
	public void agregarGrupo(Grupo grupo){
		grupos.add(grupo);
	}
	public ArrayList<Estudiante> getEstudiantes() {
		return estudiantes;
	}
	public void setEstudiantes(ArrayList<Estudiante> estudiantes) {
		this.estudiantes = estudiantes;
	}
	public void agregarEstudiante(Estudiante estudiante){
		estudiantes.add(estudiante);
	}
	public ArrayList<Profesor> getProfesores() {
		return profesores;
	}
	public void setProfesores(ArrayList<Profesor> profesores) {
		this.profesores = profesores;
	}
	public void agregarProfesor(Profesor profesor){
		this.profesores.add(profesor);
	}
	public ArrayList<NoDocente> getNoDocentes() {
		return noDocentes;
	}
	public void setNoDocentes(ArrayList<NoDocente> noDocentes) {
		this.noDocentes = noDocentes;
	}
	public void agregarNoDocente(NoDocente noDocente){
		noDocentes.add(noDocente);
	}
	public ArrayList<PlanDocente> getPlanesDocentes() {
		return planesDocentes;
	}
	public void setPlanesDocentes(ArrayList<PlanDocente> planesDocentes) {
		this.planesDocentes = planesDocentes;
	}
	public void agregarPlanDocente(PlanDocente planDocente){
		planesDocentes.add(planDocente);
	}

	public PlanEstudio getPlanEstudio() {
		return planEstudio;
	}

	public void setPlanEstudio(PlanEstudio planEstudio) {
		this.planEstudio = planEstudio;
	}
	}
	
			
	


