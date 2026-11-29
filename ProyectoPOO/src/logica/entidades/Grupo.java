package logica.entidades;

import java.util.ArrayList;

public class Grupo {
	private String nombre;
	private int año;
	private boolean grupoDeArrastre;
	private ArrayList <Estudiante> estudiantes;
	
	public Grupo(String nombre, int año, boolean grupoArrastre, ArrayList<Estudiante>estudiantes){
		this.setNombre(nombre);
		this.setAño(año);
		this.setGrupoDeArrastre(isGrupoDeArrastre());
		ArrayList<Estudiante>estudiantesGrupo= new ArrayList<Estudiante>();
	}
	public String getNombre() {
		return nombre;
	}
	public void setNombre(String nombre) {
		this.nombre = nombre;
	}
	public int getAño() {
		return año;
	}
	public void setAño(int año) {
		this.año = año;
	}
	public boolean isGrupoDeArrastre(){
		return grupoDeArrastre;
	}
	public void setGrupoDeArrastre(boolean grupoDeArrastre) {
		this.grupoDeArrastre = grupoDeArrastre;
	}

}
