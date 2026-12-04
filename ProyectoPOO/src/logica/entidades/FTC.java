package logica.entidades;
import java.util.ArrayList;

import logica.enumerados.EstadoAsignatura;

public class FTC {
	private ArrayList<Grupo> grupos;
	private ArrayList<Estudiante>estudiantes;
	private ArrayList<Profesor>profesores;
	private ArrayList<NoDocente>noDocentes;
	private ArrayList<PlanDocente>planesDocentes;
	private PlanEstudio planEstudio;
	static private FTC instancia = null;
	
	private FTC(){
		planesDocentes= new ArrayList<PlanDocente>();
		noDocentes= new ArrayList<NoDocente>();
		profesores= new ArrayList<Profesor>();
		estudiantes= new ArrayList<Estudiante>();
		grupos= new ArrayList<Grupo>();
		this.setPlanEstudio(new PlanEstudio());
	
	}
	
	public static FTC getInstancia() {
	    if (instancia == null) {
	        instancia = new FTC();
	        System.out.println("Se creo una instancia.");
	    }

	    return instancia;
	}
	
	
	public ArrayList<Grupo> getGrupos() {
		return grupos;
	}
	public void setGrupos(ArrayList<Grupo> grupos) {
		this.grupos = grupos;
	}
	public void agregarGrupo(Grupo grupo){
		grupos.add(grupo);
	}
	public ArrayList<Estudiante> getEstudiantes() {
		return estudiantes;
	}
	public void setEstudiantes(ArrayList<Estudiante> estudiantes) {
		this.estudiantes = estudiantes;
	}
	public void agregarEstudiante(Estudiante estudiante){
		estudiantes.add(estudiante);
	}
	public ArrayList<Profesor> getProfesores() {
		return profesores;
	}
	public void setProfesores(ArrayList<Profesor> profesores) {
		this.profesores = profesores;
	}
	public void agregarProfesor(Profesor profesor){
		this.profesores.add(profesor);
	}
	public ArrayList<NoDocente> getNoDocentes() {
		return noDocentes;
	}
	public void setNoDocentes(ArrayList<NoDocente> noDocentes) {
		this.noDocentes = noDocentes;
	}
	public void agregarNoDocente(NoDocente noDocente){
		noDocentes.add(noDocente);
	}
	public ArrayList<PlanDocente> getPlanesDocentes() {
		return planesDocentes;
	}
	public void setPlanesDocentes(ArrayList<PlanDocente> planesDocentes) {
		this.planesDocentes = planesDocentes;
	}
	public void agregarPlanDocente(PlanDocente planDocente){
		planesDocentes.add(planDocente);
	}

	public PlanEstudio getPlanEstudio() {
		return planEstudio;
	}

	public void setPlanEstudio(PlanEstudio planEstudio) {
		this.planEstudio = planEstudio;
	}
	

	//Reporte2



	public ArrayList<PlanDocente> PlanDocentePorProfesor (Profesor profesor) {
	ArrayList<PlanDocente>pD= new ArrayList<PlanDocente>();
	for(int i=0; i<getPlanesDocentes().size(); i++){
		if(getPlanesDocentes().get(i).getProfesor() == profesor){
			pD.add(getPlanesDocentes().get(i));	
		}
	}

	return pD;
	}
	

	//Reporte1
	public float calcularSalario(Profesor p){
		float salariof = 0;
		switch(p.getCategoriaCientifica()){
		case MASTER:
			 salariof=this.salarioXcategoriaDocente(p) + 380;
			break;
		case DOCTOR:
			salariof=this.salarioXcategoriaDocente(p) + 550;
			break;
		case NINGUNA:
			salariof=this.salarioXcategoriaDocente(p);
			break;
		}
		
		return salariof;
	}
	//FuncionAux Reporte1
	public float salarioXcategoriaDocente(Profesor p){
		float salario = 0;
		switch(p.getCategoriaDocente()){
		case INSTRUCTOR:
			salario = p.getSalario();
			break;
		case ASISTENTE:
			salario = p.getSalario() + 200;
			break;
		case PROFESOR_AUXILIAR:
			salario = p.getSalario() + 300;
			break;
		case  PROFESOR_TITULAR:
			salario = p.getSalario() + 540;
			break;
		}
		return salario;
	}
	
	
	//Reporte4
	
	public Object[][] NotasFinalesPorGrupo(Grupo grupo) {

	    ArrayList<Object[]> filas = new ArrayList<Object[]>();

	    for (int i = 0; i < grupo.getEstudiantes().size(); i++) {

	        Estudiante estudiante = grupo.getEstudiantes().get(i);

	        for (int j = 0; j < estudiante.getEvaluaciones().size(); j++) {

	            Evaluacion evaluacion = estudiante.getEvaluaciones().get(j);

	            String nombreEstudiante = estudiante.getNombre();

	            String nombreAsignatura = evaluacion.getAsignatura().getNombre();

	            int nota1 = evaluacion.getNota1();
	            int nota2 = evaluacion.getNota2();

	            int notaFinal;

	            EstadoAsignatura estado = evaluacion.getEstadoAsignatura();

	            if (estado == EstadoAsignatura.ABONADA) {
	                notaFinal = 0;
	            }
	            else if (nota1 ==0 || nota2 == 0) {
	                notaFinal = 2;
	            }
	            else if (nota1 == 5 && nota2 == 5) {
	                notaFinal = 5;
	            }
	            else if (nota1 == 4 && nota2 == 5) {
	                notaFinal = 5;
	            }
	            else if (nota1 == 3 && nota2 == 5) {
	                notaFinal = 4;
	            }
	            else if (nota1 == 2 && nota2 == 5) {
	                notaFinal = 3;
	            }
	            else if (nota1 == 4 && nota2 == 4) {
	                notaFinal = 4;
	            }
	            else if (nota1 == 3 && nota2 == 4) {
	                notaFinal = 3;
	            }
	            else if (nota1 == 2 && nota2 == 4) {
	                notaFinal = 3;
	            }
	            else if (nota1 == 3 && nota2 == 3) {
	                notaFinal = 3;
	            }
	            else if (nota1 == 2 && nota2 == 3) {
	                notaFinal = 2;
	            }
	            else {
	                notaFinal = 2;
	            }

	            Object[] fila = {
	                nombreEstudiante,
	                nombreAsignatura,
	                nota1,
	                nota2 == 0 ? "-" : nota2,
	                estado == EstadoAsignatura.ABONADA ? "-" : notaFinal,
	                estado.toString()
	            };

	            filas.add(fila);
	        }
	    }

	    Object[][] tabla = new Object[filas.size()][6];

	    for (int i = 0; i < filas.size(); i++) {
	        tabla[i] = filas.get(i);
	    }

	    return tabla;
	}
	
	}

	


