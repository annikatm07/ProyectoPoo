package controladora;
import logica.entidades.*;

import  java.util.ArrayList;

public class ControladoraReporte1 {
	public float obtenerSalario(Profesor p){
		float salario = FTC.getInstancia().calcularSalario(p);
		return salario;
	}
	
	public ArrayList<Profesor> obtenerProfesores(){
		ArrayList<Profesor> profesores = FTC.getInstancia().getProfesores();
		return profesores;
	}

}
