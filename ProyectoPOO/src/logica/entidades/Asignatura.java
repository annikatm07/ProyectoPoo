package logica.entidades;

public class Asignatura {
	private String nombre;
	private int año;
	private int semestre;
	private int horasClase;
	public String getNombre() {
		return nombre;
	}
	
	public Asignatura(String nombre, int año, int semestre, int horasClase) {
		this.setNombre(nombre);
		this.setAño(año);
		this.setSemestre(semestre);
		this.setHorasClase(horasClase);
	}
	
	public void setNombre(String nombre) {
		this.nombre = nombre;
	}
	public int getAño() {
		return año;
	}
	public void setAño(int año) {
		this.año = año;
	}
	public int getSemestre() {
		return semestre;
	}
	public void setSemestre(int semestre) {
		this.semestre = semestre;
	}
	public int getHorasClase() {
		return horasClase;
	}
	public void setHorasClase(int horasClase) {
		this.horasClase = horasClase;
	}
}
