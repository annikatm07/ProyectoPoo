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
		boolean esValido=false;
		if(ci == null || ci.isEmpty()){
			throw new IllegalArgumentException("ERROR : El carnet de identidad no puede ser nulo o vacío.");
		}if(ci.length() != 11){
			System.out.println("CI recibido: [" + ci + "]");
			System.out.println("Cantidad de caracteres: " + ci.length());
			throw new IllegalArgumentException("ERROR : El carnet debe contener 11 caracteres.");
		}for(int i = 0;i<ci.length();i++){
			char c = ci.charAt(i);
			if(c < '0' || c > '9'){
				throw new IllegalArgumentException("ERROR : Caracter inválido en posición" + i + ":" + c + ".Solo se permiten dígitos del 0-9.");
			}
			try {
			    DateTimeFormatter formatter = DateTimeFormatter.ofPattern("uuMMdd")
			            .withResolverStyle(ResolverStyle.STRICT);

			    LocalDate.parse(ci.substring(0, 6), formatter);
			    esValido = true;

			} catch (DateTimeParseException e) {

			}
			
		}if(esValido){
		this.ci = ci;
		}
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
