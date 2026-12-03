package logica.entidades;

import java.util.ArrayList;

import logica.entidades.*;;

public class Estudiante extends Persona {
	private String centroLaboral;
	private int año;
	private String organismoCentro;
	private ArrayList<Evaluacion>evaluaciones;
	
	public Estudiante(String nombre, String ci, String direccion, String centroLaboral, int año, String organismoCentro){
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
	public int getAño() {
		return año;
	}
	public void setAño(int año) {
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
