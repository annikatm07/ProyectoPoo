package logica.entidades;

import java.util.ArrayList;

import logica.enumerados.AnnoAcademico;

public class Grupo {
	private String nombre;
	private AnnoAcademico año;
	private boolean grupoDeArrastre;
	private ArrayList<Estudiante> estudiantes;
	
	public Grupo(String nombre, AnnoAcademico año, boolean grupoArrastre, ArrayList<Estudiante>estudiantes){
		this.setNombre(nombre);
		this.setAño(año);
		this.setGrupoDeArrastre(isGrupoDeArrastre());
		this.setGrupoDeArrastre(grupoArrastre);
		this.setEstudiantes(estudiantes);
		
	}
	
	public String getNombre() {
		return nombre;
	}
	
	public void setNombre(String nombre) {
		this.nombre = nombre;
	}
	
	public AnnoAcademico getAño() {
		return año;
	}

	public void setAño(AnnoAcademico año) {
		this.año = año;
	}

	public boolean isGrupoDeArrastre(){
		return grupoDeArrastre;
	}
	
	public void setGrupoDeArrastre(boolean grupoDeArrastre) {
		this.grupoDeArrastre = grupoDeArrastre;
	}

	public ArrayList<Estudiante> getEstudiantes() {
		return estudiantes;
	}

	public void setEstudiantes(ArrayList<Estudiante> estudiantes) {
		this.estudiantes = estudiantes;
	}
	
}
