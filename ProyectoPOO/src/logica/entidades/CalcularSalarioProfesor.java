package logica.entidades;
import logica.enumerados.*;

public class CalcularSalarioProfesor {

	
	public float calcularSalario(Profesor p){
		float salariof = 0;
		switch(p.getCategoriaCientifica()){
		case MASTER:
			 salariof=this.salarioXcategoriaDocente(p) + 380;
			break;
		case DOCTOR:
			salariof=this.salarioXcategoriaDocente(p) + 550;
			break;
		case NINGUNA:
			salariof=this.salarioXcategoriaDocente(p);
			break;
		}
		
		return salariof;
	}
	
	public float salarioXcategoriaDocente(Profesor p){
		float salario = 0;
		switch(p.getCategoriaDocente()){
		case INSTRUCTOR:
			salario = p.getSalario();
			break;
		case ASISTENTE:
			salario = p.getSalario() + 200;
			break;
		case PROFESOR_AUXILIAR:
			salario = p.getSalario() + 300;
			break;
		case  PROFESOR_TITULAR:
			salario = p.getSalario() + 540;
			break;
		}
		return salario;
	}
	

}
