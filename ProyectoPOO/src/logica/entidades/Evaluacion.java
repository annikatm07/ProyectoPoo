package logica.entidades;

import logica.enumerados.*;

public class Evaluacion {
	private int nota1;//Son de 2 a 5?
	private int nota2;
	private Asignatura asignatura;
	private EstadoAsignatura estadoAsignatura; //Los enum llevan get y set?
	
	
	
	public int getNota1() {
		return nota1;
	}
	public void setNota1(int nota1) {
		this.nota1 = nota1;
	}
	public int getNota2() {
		return nota2;
	}
	public void setNota2(int nota2) {
		this.nota2 = nota2;
	}

}
