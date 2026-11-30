package logica.entidades;
import java.util.ArrayList;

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
	
	public static FTC getInstancia() throws Exception{
		if(instancia == null){
			instancia = new FTC();
			System.out.println("Se creo una instancia.");
		}else{
				throw new Exception("Existe una instancia.");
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
	

	//Reportes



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
	
	
	}

	


