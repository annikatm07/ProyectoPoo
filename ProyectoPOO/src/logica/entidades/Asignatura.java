package logica.entidades;

import logica.enumerados.AñoAcademico;
import logica.enumerados.Semestre;

public class Asignatura {
	private String nombre;
	private AñoAcademico año;
	private Semestre semestre;
	private int horasClase;
	
	public Asignatura(String nombre, AñoAcademico año, Semestre semestre, int horasClase) {
		this.setNombre(nombre);
		this.setAño(año);
		this.setSemestre(semestre);
		this.setHorasClase(horasClase);
	}
	
	public String getNombre() {
		return nombre;
	}
	
	public void setNombre(String nombre) {
		this.nombre = nombre;
	}
	
	public AñoAcademico getAño() {
		return año;
	}

	public void setAño(AñoAcademico año) {
		this.año = año;
	}

	public Semestre getSemestre() {
		return semestre;
	}

	public void setSemestre(Semestre semestre) {
		this.semestre = semestre;
	}

	public int getHorasClase() {
		return horasClase;
	}
	public void setHorasClase(int horasClase) {
		this.horasClase = horasClase;
	}
}
