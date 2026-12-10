package logica.entidades;

import logica.enumerados.AnnoAcademico;
import logica.enumerados.Semestre;

public class Asignatura {
	private String nombre;
	private AnnoAcademico anno;
	private Semestre semestre;
	private int horasClase;
	private String id;
	
	public Asignatura(String nombre, AnnoAcademico anno, Semestre semestre, int horasClase, String id) {
		this.setNombre(nombre);
		this.setAnno(anno);
		this.setSemestre(semestre);
		this.setHorasClase(horasClase);
		this.setId(id);
	}
	
	public String getNombre() {
		return nombre;
	}
	
	public void setNombre(String nombre) {
		this.nombre = nombre;
	}
	
	public AnnoAcademico getAnno() {
		return anno;
	}

	public void setAnno(AnnoAcademico anno) {
		this.anno = anno;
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

	public String getId() {
		return id;
	}

	public void setId(String id) {
		this.id = id;
	}
}
