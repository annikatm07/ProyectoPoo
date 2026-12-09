package logica.entidades;

import logica.enumerados.CargoConsejo;
import logica.enumerados.CategoriaCientifica;
import logica.enumerados.CategoriaDocente;

public class Profesor extends Persona{
	
	private String centroLaboral;
	private String organismoCentro;
	private float salario;
	private CategoriaDocente categoriaDocente;
	private CargoConsejo cargoConsejo;
	private CategoriaCientifica categoriaCientifica;
	private String id;
	
	public Profesor(String nombre, String ci, String direccion, String centroLaboral, String organismoCentro,float salario,CategoriaDocente categoriaDocente,CargoConsejo cargoConsejo,CategoriaCientifica categoriaCientifica,String id ) {
		super(nombre, ci, direccion);
		this.setCentroLaboral(centroLaboral);
		this.setOrganismoCentro(organismoCentro);
		this.setSalario(salario);
		this.setCategoriaDocente (categoriaDocente);
		this.setCargoConsejo (cargoConsejo);
		this.setCategoriaCientifica (categoriaCientifica);
		this.setId(id);
	}
    
	public CategoriaCientifica getCategoriaCientifica() {
		return categoriaCientifica;
	}
	public void setCategoriaCientifica(CategoriaCientifica categoriaCientifica) {
		this.categoriaCientifica = categoriaCientifica;
	}
	public String getOrganismoCentro() {
		return organismoCentro;
	}
	public void setOrganismoCentro(String organismoCentro) {
		this.organismoCentro = organismoCentro;
	}
	public float getSalario() {
		return salario;
	}
	public void setSalario(float salario) {
		this.salario = salario;
	}
	public CategoriaDocente getCategoriaDocente() {
		return categoriaDocente;
	}
	public void setCategoriaDocente(CategoriaDocente categoriaDocente) {
		this.categoriaDocente = categoriaDocente;
	}
	public CargoConsejo getCargoConsejo() {
		return cargoConsejo;
	}
	public void setCargoConsejo(CargoConsejo cargoConsejo) {
		this.cargoConsejo = cargoConsejo;
	}

	public String getCentroLaboral() {
		return centroLaboral;
	}

	public void setCentroLaboral(String centroLaboral) {
		this.centroLaboral = centroLaboral;
	}

	public String getId() {
		return id;
	}

	public void setId(String id) {
		this.id = id;
	}
	
}
