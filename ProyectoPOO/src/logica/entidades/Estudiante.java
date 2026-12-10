package logica.entidades;

import java.util.ArrayList;
import java.util.UUID;

import logica.entidades.*;
import logica.enumerados.AnnoAcademico;
import logica.enumerados.EstadoAsignatura;
import logica.enumerados.Nota;

public class Estudiante extends Persona {
	private String id;
	private String centroLaboral;
	private AnnoAcademico anno;
	private String organismoCentro;
	private ArrayList<Evaluacion>evaluaciones;
	
	public Estudiante(String nombre, String ci, String direccion, String centroLaboral, AnnoAcademico anno, String organismoCentro){
		super(nombre, ci, direccion);
		this.id = UUID.randomUUID().toString();
		this.setCentroLaboral(centroLaboral);
		this.setAnno(anno);
		this.setOrganismoCentro(organismoCentro);
		this.evaluaciones = new ArrayList<Evaluacion>();
	}
	
	public String getId() {
		return id;
	}

	public String getCentroLaboral() {
		return centroLaboral;
	}
	
	public void setCentroLaboral(String centroLaboral) {
		this.centroLaboral = centroLaboral;
	}
	
	public AnnoAcademico getAnno() {
		return anno;
	}
	
	public void setAnno(AnnoAcademico anno) {
		this.anno = anno;
	}
	
	public String getOrganismoCentro() {
		return organismoCentro;
	}
	
	public void setOrganismoCentro(String organismoCentro) {
		this.organismoCentro = organismoCentro;
	}
	
	public ArrayList<Evaluacion> getEvaluaciones() {
		return evaluaciones;
	}
	
	public void setEvaluaciones(ArrayList<Evaluacion> evaluaciones) {
		this.evaluaciones = evaluaciones;
	}
	
	//EVALUACION

	public void crearEvaluacion(Nota nota1, Nota nota2, EstadoAsignatura estadoAsignatura, Asignatura asignatura) {
		Evaluacion nuevo = new Evaluacion(nota1, nota2, estadoAsignatura, asignatura);
		this.evaluaciones.add(nuevo);	

	}
	
	public void modificarEvaluacion(String id,Nota nota1, Nota nota2, EstadoAsignatura estadoAsignatura, Asignatura asignatura){
		Evaluacion evaluacion = buscarEvaluacion(id);
		if (evaluacion!= null) {
			evaluacion.setAsignatura(asignatura);;
			evaluacion.setEstadoAsignatura(estadoAsignatura);;
			evaluacion.setNota1(nota1);
			evaluacion.setNota2(nota2);
		}
	}

	public Evaluacion buscarEvaluacion(String id) {
		Evaluacion evaluacion = null;
		for (int i = 0; i < this.evaluaciones.size(); i++) {
			Evaluacion e = this.evaluaciones.get(i);
			if (e != null && e.getId() != null && e.getId().equals(id)) {
				evaluacion = e;
				break;
			}
		}
		return evaluacion;
	}

	public void eliminarEvaluacion(String id) {
		for(int i = 0; i < evaluaciones.size(); i++){
			if(evaluaciones.get(i).getId().equals(id)){
				evaluaciones.remove(i);
			}
		}
	}
	
}
