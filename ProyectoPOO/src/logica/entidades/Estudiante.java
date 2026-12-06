package logica.entidades;

import java.util.ArrayList;

import logica.entidades.*;
import logica.enumerados.AnnoAcademico;

public class Estudiante extends Persona {
	private String centroLaboral;
	private AnnoAcademico año;
	private String organismoCentro;
	private ArrayList<Evaluacion>evaluaciones;
	
	public Estudiante(String nombre, String ci, String direccion, String centroLaboral, AnnoAcademico año, String organismoCentro){
		super(nombre, ci, direccion);
		this.setCentroLaboral(centroLaboral);
		this.setAño(año);
		this.setOrganismoCentro(organismoCentro);
		this.evaluaciones = new ArrayList<Evaluacion>();
	}
	
	public String getCentroLaboral() {
		return centroLaboral;
	}
	
	public void setCentroLaboral(String centroLaboral) {
		this.centroLaboral = centroLaboral;
	}
	
	public AnnoAcademico getAño() {
		return año;
	}
	
	public void setAño(AnnoAcademico año) {
		this.año = año;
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
	
}
