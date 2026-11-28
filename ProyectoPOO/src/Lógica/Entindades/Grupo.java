package Lógica.Entindades;

public class Grupo {
	private String nombre;
	private int año;
	private boolean grupoDeArrastre;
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
