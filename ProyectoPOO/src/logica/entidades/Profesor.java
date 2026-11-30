package logica.entidades;

import logica.enumerados.CargoConsejo;
import logica.enumerados.CategoriaCientifica;
import logica.enumerados.CategoriaDocente;

public class Profesor extends Persona{
	//BORRAR ESTE CONSTRUCTOR

	public Profesor(String nombre, String ci, String direccion) {
		super(nombre, ci, direccion);
	}
	private String organismoCentro;
	private float salario;
	private CategoriaDocente categoriaDocente;
	private CargoConsejo cargoConsejo;
	private CategoriaCientifica categoriaCientifica;
    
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
	
}
