package logica.entidades;

import java.util.ArrayList;

import logica.enumerados.AñoAcademico;

public class Grupo {
	private String nombre;
	private AñoAcademico año;
	private boolean grupoDeArrastre;
	private ArrayList<Estudiante> estudiantes;
	
	public Grupo(String nombre, AñoAcademico año, boolean grupoArrastre, ArrayList<Estudiante>estudiantes){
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
	
	public AñoAcademico getAño() {
		return año;
	}

	public void setAño(AñoAcademico año) {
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
