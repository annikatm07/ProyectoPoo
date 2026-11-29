package logica.entidades;

import java.util.ArrayList;

public class PlanEstudio { 
  private ArrayList <Asignatura>asignaturas;

public ArrayList <Asignatura> getAsignaturas() {
	return asignaturas;
}

public void setAsignaturas(ArrayList <Asignatura> asignaturas) {
	this.asignaturas = asignaturas;
}
public void agregarAsignatura(Asignatura asignatura){
	asignaturas.add(asignatura);
}
}
