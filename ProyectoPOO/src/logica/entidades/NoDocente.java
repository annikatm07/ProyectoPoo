package logica.entidades;

import logica.enumerados.AreaLaboral;

public class NoDocente extends Persona{
	private AreaLaboral areaLaboral;
	private float salario;

	public NoDocente(String nombre, String ci, String direccion) {
		super(nombre, ci, direccion);
		this.setAreaLaboral(areaLaboral);
		this.setSalario(salario);
	}
	
	public AreaLaboral getAreaLaboral() {
		return areaLaboral;
	}
	
	public void setAreaLaboral(AreaLaboral areaLaboral) {
		this.areaLaboral = areaLaboral;
	}
	
	public float getSalario() {
		return salario;
	}
	
	public void setSalario(float salario) {
		this.salario = salario;
	}
	
}
