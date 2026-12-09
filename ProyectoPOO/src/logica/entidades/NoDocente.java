package logica.entidades;

import logica.enumerados.AreaLaboral;

public class NoDocente extends Persona{
	private AreaLaboral areaLaboral;
	private float salario;
	private String id;
	
	public NoDocente(String nombre, String ci, String direccion,
	        AreaLaboral areaLaboral, float salario,String id) {

	    super(nombre, ci, direccion);
	    this.setAreaLaboral(areaLaboral);
	    this.setSalario(salario);
	    this.setId(id);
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


	public String getId() {
		return id;
	}


	public void setId(String id) {
		this.id = id;
	}
	
}
