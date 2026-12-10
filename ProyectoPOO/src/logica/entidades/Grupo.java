package logica.entidades;

import java.util.ArrayList;
import java.util.UUID;

import logica.enumerados.AnnoAcademico;

public class Grupo {
	private String id;
	private String nombre;
	private AnnoAcademico anno;
	private boolean grupoDeArrastre;
	private ArrayList<Estudiante> estudiantes;
	
	public Grupo(String nombre, AnnoAcademico anno, boolean grupoArrastre, ArrayList<Estudiante> estudiantes){
		this.id = UUID.randomUUID().toString();
		this.setNombre(nombre);
		this.setAnno(anno);
		this.setGrupoDeArrastre(isGrupoDeArrastre());
		this.setGrupoDeArrastre(grupoArrastre);
		this.setEstudiantes(estudiantes);
	}
	
	public String getId(){
		return id;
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
