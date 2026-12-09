package logica.entidades;

import java.util.ArrayList;

public class PlanEstudio {

    private int id;
    private ArrayList<Asignatura> asignaturas;

    public PlanEstudio(int id) {
        this.id = id;
        this.asignaturas = new ArrayList<Asignatura>();
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public ArrayList<Asignatura> getAsignaturas() {
        return asignaturas;
    }

    public void setAsignaturas(ArrayList<Asignatura> asignaturas) {
        this.asignaturas = asignaturas;
    }
    public void agregarAsignatura(Asignatura asignatura){
    	asignaturas.add(asignatura);
	}
}