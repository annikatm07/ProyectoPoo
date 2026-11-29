package logica.entidades;

import logica.enumerados.AreaLaboral;



public class NoDocente extends Persona{
	public NoDocente(String nombre, String ci, String direccion) {
		super(nombre, ci, direccion);
		// TODO Auto-generated constructor stub
	}
	private AreaLaboral areaLaboral;
	private float salario;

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
