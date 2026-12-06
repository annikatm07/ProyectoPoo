package logica.entidades;

import logica.enumerados.*;

public class Evaluacion {
	private Nota nota1;
	private Nota nota2;
	private EstadoAsignatura estadoAsignatura;
	private Asignatura asignatura;

	public Evaluacion(Nota nota1, Nota nota2, EstadoAsignatura estadoAsignatura, Asignatura asignatura) {
		this.setNota1(nota1);
		this.setNota2(nota2);
		this.estadoAsignatura = estadoAsignatura;
		this.asignatura = asignatura;
	}

	public Nota getNota1() {
		return nota1;
	}

	public void setNota1(Nota nota1) {
		this.nota1 = nota1;
	}

	public Nota getNota2() {
		return nota2;
	}

	public void setNota2(Nota nota2) {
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
