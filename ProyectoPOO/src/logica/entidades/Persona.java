package logica.entidades;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.time.format.ResolverStyle;

public abstract class Persona {
	protected String nombre;
	protected String ci;
	protected String direccion;
	
	public Persona(String nombre, String ci, String direccion){
		this.setCi(ci);
		this.setNombre(nombre);
		this.setDireccion(direccion);
	}
	public String getCi() {
		return ci;
	}


	public void setCi(String ci) {
		this.ci = ci;
	}


	public String getNombre() {
		return nombre;
	}


	public void setNombre(String nombre) {
		this.nombre = nombre;
	}


	public String getDireccion() {
		return direccion;
	}


	public void setDireccion(String direccion) {
		this.direccion = direccion;
	}
}
