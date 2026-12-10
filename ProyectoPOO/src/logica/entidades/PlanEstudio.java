package logica.entidades;

import java.util.ArrayList;

public class PlanEstudio {

    private String id;
    private String nombre;
    private ArrayList<Asignatura> asignaturas;

    public PlanEstudio(String id, String nombre) {
        this.id = id;
        this.nombre = nombre;
        this.asignaturas = new ArrayList<Asignatura>();
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public ArrayList<Asignatura> getAsignaturas() {
        return asignaturas;
    }

    public void setAsignaturas(ArrayList<Asignatura> asignaturas) {
        this.asignaturas = asignaturas;
    }

    public void agregarAsignatura(Asignatura asignatura) {
        asignaturas.add(asignatura);
    }
}