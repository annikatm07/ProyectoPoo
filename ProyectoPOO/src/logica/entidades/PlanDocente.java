package logica.entidades;

import java.util.UUID;

import logica.enumerados.Semestre;

public class PlanDocente {
	private String id;
	private Semestre semestre;
	private Profesor profesor;         
	private Asignatura asignatura;
	private Grupo grupo;               

	public PlanDocente(Semestre semestre, Profesor profesor, Asignatura asignatura, Grupo grupo){
		this.id = UUID.randomUUID().toString();
		this.setSemestre(semestre);
		this.setProfesor(profesor);
		this.setAsignatura(asignatura);
		this.setGrupo(grupo);
	}
	
	public String getId() {
		return id;
	}

	public Semestre getSemestre() {
		return semestre;
	}

	public void setSemestre(Semestre semestre) {
		this.semestre = semestre;
	}

	public Profesor getProfesor() {
		return profesor;
	}

	public void setProfesor(Profesor profesor) {
		this.profesor = profesor;
	}

	public Asignatura getAsignatura() {
		return asignatura;
	}

	public void setAsignatura(Asignatura asignatura) {
		this.asignatura = asignatura;
	}

	public Grupo getGrupo() {
		return grupo;
	}

	public void setGrupo(Grupo grupo) {
		this.grupo = grupo;
	}

}