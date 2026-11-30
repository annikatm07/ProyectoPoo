package logica.entidades;

public class PlanDocente {
	private int semestre;
	private Profesor profesor;         //cada profesor puede tener una o varias asignatura, igual q uno o vario grupos
	private Asignatura asignatura;
	private Grupo grupo;               

	public PlanDocente(int semestre, Profesor profesor, Asignatura asignatura, Grupo grupo){
		this.setSemestre(semestre);
		this.setProfesor(profesor);
		this.setAsignatura(asignatura);
		this.setGrupo(grupo);
	}
	public int getSemestre() {
		return semestre;
	}

	public void setSemestre(int semestre) {
		this.semestre = semestre;
	}

	public Profesor getProfesor() {
		return profesor;
	}

	public void setProfesor(Profesor profesor) {
		this.profesor = profesor;
	}

	public Asignatura getAsignatura() {
		return asignatura;
	}

	public void setAsignatura(Asignatura asignatura) {
		this.asignatura = asignatura;
	}

	public Grupo getGrupo() {
		return grupo;
	}

	public void setGrupo(Grupo grupo) {
		this.grupo = grupo;
	}

	
	}
	

