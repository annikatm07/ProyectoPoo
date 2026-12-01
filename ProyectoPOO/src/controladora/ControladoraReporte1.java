package controladora;
import logica.entidades.*;

import  java.util.ArrayList;

public class ControladoraReporte1 {
	public float obtenerSalario(Profesor p) throws Exception{// preguntar a la ia lo del trows a chat gpt y a deep seek
		float salario = FTC.getInstancia().calcularSalario(p);
		return salario;
	}
	
	public ArrayList<Profesor> obtenerProfesores() throws Exception{
		ArrayList<Profesor> profesores = FTC.getInstancia().getProfesores();
		return profesores;
	}

}
