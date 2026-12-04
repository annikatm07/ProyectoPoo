package logica.entidades;

import logica.enumerados.*;

public class Evaluacion {
	private int nota1;
	private int nota2;
	private EstadoAsignatura estadoAsignatura;
	private Asignatura asignatura;
	
	public Evaluacion(int nota1, int nota2, EstadoAsignatura estadoAsignatura, Asignatura asignatura) {
	    this.nota1 = nota1;
	    this.nota2 = nota2;
	    this.estadoAsignatura = estadoAsignatura;
	    this.asignatura = asignatura;
	}
	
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
	public EstadoAsignatura getEstadoAsignatura() {
		return estadoAsignatura;
	}
	public void setEstadoAsignatura(EstadoAsignatura estadoAsignatura) {
		this.estadoAsignatura = estadoAsignatura;
	}
	public Asignatura getAsignatura() {
		return asignatura;
	}
	public void setAsignatura(Asignatura asignatura) {
		this.asignatura = asignatura;
	}

}
