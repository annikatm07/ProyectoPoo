package logica.entidades;
import java.util.ArrayList;

import logica.enumerados.*;


public class FTC {
	private ArrayList<Grupo> grupos;
	private ArrayList<Estudiante>estudiantes;
	private ArrayList<Profesor>profesores;
	private ArrayList<NoDocente>noDocentes;
	private ArrayList<PlanDocente>planesDocentes;
	private ArrayList<PlanEstudio> planesEstudio;
	private ArrayList<Asignatura> asignaturas;
	static private FTC instancia = null;

	private FTC(){
		planesDocentes= new ArrayList<PlanDocente>();
		noDocentes= new ArrayList<NoDocente>();
		profesores= new ArrayList<Profesor>();
		estudiantes= new ArrayList<Estudiante>();
		grupos= new ArrayList<Grupo>();
		planesEstudio= new ArrayList<PlanEstudio>();
		asignaturas = new ArrayList<Asignatura>();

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

	public ArrayList<PlanEstudio> getPlanEstudio() {
		return planesEstudio;
	}

	public void setPlanesEstudio(ArrayList<PlanEstudio> planesEstudio) {
		this.planesEstudio = planesEstudio;
	}
	public void agregarPlanEstudio(PlanEstudio planEstudio){
		planesEstudio.add(planEstudio);
	}

	public ArrayList<Asignatura> getAsignaturas() {
		return asignaturas;
	}

	public void agregarAsignatura(Asignatura asignatura) {
		asignaturas.add(asignatura);
	}

	//Reporte4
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

	//Reporte2
	public Object[][] NotasFinalesPorGrupo(Grupo grupo) {
		ArrayList<Object[]> filas = new ArrayList<Object[]>();
		for (int i = 0; i < grupo.getEstudiantes().size(); i++) {
			Estudiante estudiante = grupo.getEstudiantes().get(i);
			for (int j = 0; j < estudiante.getEvaluaciones().size(); j++) {
				Evaluacion evaluacion = estudiante.getEvaluaciones().get(j);
				String nombreEstudiante = estudiante.getNombre();
				String nombreAsignatura = evaluacion.getAsignatura().getNombre();
				Nota nota1 = evaluacion.getNota1();
				Nota nota2 = evaluacion.getNota2();
				int notaFinal;
				EstadoAsignatura estado = evaluacion.getEstadoAsignatura();
				if (nota1 == Nota.NE || nota2 == Nota.NE) {
					notaFinal = 2;
				}
				else if (nota1 == Nota.CINCO && nota2 == Nota.CINCO) {
					notaFinal = 5;
				}
				else if (nota1 == Nota.CUATRO && nota2 == Nota.CINCO) {
					notaFinal = 5;
				}
				else if (nota1 == Nota.TRES && nota2 == Nota.CINCO) {
					notaFinal = 4;
				}
				else if (nota1 == Nota.DOS && nota2 == Nota.CINCO) {
					notaFinal = 3;
				}
				else if (nota1 == Nota.CUATRO && nota2 == Nota.CUATRO) {
					notaFinal = 4;
				}
				else if (nota1 == Nota.TRES && nota2 == Nota.CUATRO) {
					notaFinal = 3;
				}
				else if (nota1 == Nota.DOS && nota2 == Nota.CUATRO) {
					notaFinal = 3;
				}
				else if (nota1 == Nota.TRES && nota2 == Nota.TRES) {
					notaFinal = 3;
				}
				else if (nota1 == Nota.DOS && nota2 == Nota.TRES) {
					notaFinal = 2;
				}
				else {
					notaFinal = 2;
				}

				Object[] fila = {
						nombreEstudiante,
						nombreAsignatura,
						nota1 == Nota.NE ? "-" : nota1,
								nota2 == Nota.NE ? "-" : nota2,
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

	//crear profesores
	// CREAR PROFESOR

	public void crearProfesor(String nombre, String ci, String direccion,
			String centroLaboral, String organismoCentro, float salario,
			CategoriaDocente categoriaDocente, CargoConsejo cargoConsejo,
			CategoriaCientifica categoriaCientifica, String id) {

		if (!existeIdProfesor(id)) {

			Profesor nuevo = new Profesor(nombre, ci, direccion,
					centroLaboral, organismoCentro, salario,
					categoriaDocente, cargoConsejo, categoriaCientifica, id);

			profesores.add(nuevo);
		}
	}
	//	Reporte3
	public ArrayList<ArrayList<Estudiante>> agruparEstXcantArrastres() {
		ArrayList<ArrayList<Estudiante>> estudiantesA = new ArrayList<>();
		ArrayList <Estudiante> lista1 = new ArrayList<>();
		ArrayList <Estudiante> lista2 = new ArrayList<>();
		ArrayList <Estudiante> lista3 = new ArrayList<>();
		int cantidadArrastres;
		for(Estudiante e : this.getEstudiantes()){
			cantidadArrastres = 0;
			for(Evaluacion eval : e.getEvaluaciones()){
				if(eval.getEstadoAsignatura() == EstadoAsignatura.ARRASTRE){
					cantidadArrastres++;
				}
				switch(cantidadArrastres){
				case 0 :
					lista1.add(e);
					break;
				case 1 :
					lista2.add(e);
					break;
				case 2 :
					lista3.add(e);
					break;
				}
			}
		}
		estudiantesA.add(lista1);
		estudiantesA.add(lista2);
		estudiantesA.add(lista3);
		return estudiantesA;
	}
	// Estudiante
	public void crearEstudiante(String nombre, String ci, String direccion,String centroLaboral, String organismoCentro,AnnoAcademico annoAcademico) {
		Estudiante nuevo = new Estudiante(nombre, ci, direccion,centroLaboral, annoAcademico, organismoCentro);
		this.estudiantes.add(nuevo);
	}

	public void modificarEstudiante(String id, String nombre, String ci, String direccion,String centroLaboral, String organismoCentro, AnnoAcademico annoAcademico){
		Estudiante estudiante = buscarEstudiante(id);
		if (estudiante != null) {
			estudiante.setNombre(nombre);
			estudiante.setCi(ci);
			estudiante.setDireccion(direccion);
			estudiante.setCentroLaboral(centroLaboral);
			estudiante.setOrganismoCentro(organismoCentro);
			estudiante.setAnno(annoAcademico);
		}
	}

	public Estudiante buscarEstudiante(String id) {
		Estudiante estudiante = null;
		for (int i = 0; i < this.estudiantes.size(); i++) {
			Estudiante e = this.estudiantes.get(i);
			if (e != null && e.getId() != null && e.getId().equals(id)) {
				estudiante = e;
				break;
			}
		}
		return estudiante;
	}

	public boolean comprobarCiModificarEstudiante(String ci, String id) {
		for (int i = 0; i < estudiantes.size(); i++) {
			Estudiante e = estudiantes.get(i);
			if (e != null && e.getCi() != null && e.getId() != null) {
				if (e.getCi().equals(ci) && !e.getId().equals(id)) {
					return false;
				}
			}
		}
		return true;
	}

	public void eliminarEstudiante(String id) {
		for(int i = 0; i < estudiantes.size(); i++){
			if(estudiantes.get(i).getId().equals(id)){
				estudiantes.remove(i);
			}
		}
	}

	//GRUPO

	public void crearGrupo(String nombre, AnnoAcademico anno, boolean grupoArrastre, ArrayList<Estudiante> estudiantes2) {
		Grupo nuevo = new Grupo(nombre, anno, grupoArrastre, estudiantes2);
		this.grupos.add(nuevo);	
	}

	public void modificarGrupo(String id,String nombre, AnnoAcademico anno, boolean grupoArrastre, ArrayList<Estudiante> estudiantes2){
		Grupo grupo = buscarGrupo(id);
		if (grupo!= null) {
			grupo.setNombre(nombre);
			grupo.setAnno(anno);
			grupo.setGrupoDeArrastre(grupoArrastre);
			grupo.setEstudiantes(estudiantes2);
		}
	}

	public Grupo buscarGrupo(String id) {
		Grupo grupo = null;
		for (int i = 0; i < this.grupos.size(); i++) {
			Grupo g = this.grupos.get(i);
			if (g != null && g.getId() != null && g.getId().equals(id)) {
				grupo = g;
				break;
			}
		}
		return grupo;
	}

	public void eliminarGrupo(String id) {
		for(int i = 0; i < grupos.size(); i++){
			if(grupos.get(i).getId().equals(id)){
				grupos.remove(i);
			}
		}
	}



	public void eliminarProfesor(String id) {

		for (int i = 0; i < profesores.size(); i++) {

			if (profesores.get(i).getId().equals(id)) {
				profesores.remove(i);
				break;
			}
		}
	}
	//PLAN DOCENTE
	public void crearPlanDocente(Semestre semestre, Profesor profesor, Asignatura asignatura, Grupo grupo) {
		PlanDocente nuevo = new PlanDocente(semestre,  profesor,  asignatura, grupo);
		this.planesDocentes.add(nuevo);
	}

	public void modificarPlanDocente(String id, Semestre semestre, Profesor profesor, Asignatura asignatura, Grupo grupo){
		PlanDocente planDocente = buscarPlanDocente(id);
		if (planDocente != null) {
			planDocente.setSemestre(semestre);
			planDocente.setProfesor(profesor);
			planDocente.setGrupo(grupo);
			planDocente.setAsignatura(asignatura);
		}
	}

	public PlanDocente buscarPlanDocente(String id) {
		PlanDocente planDocente = null;
		for (int i = 0; i < this.planesDocentes.size(); i++) {
			PlanDocente pd = this.planesDocentes.get(i);
			if (pd!= null && pd.getId() != null && pd.getId().equals(id)) {
				planDocente = pd;
				break;
			}
		}
		return planDocente;
	}


	public void eliminarPlanDocente(String id) {
		for(int i = 0; i < planesDocentes.size(); i++){
			if(planesDocentes.get(i).getId().equals(id)){
				planesDocentes.remove(i);
			}
		}
	}
	
	//Modificar Profesor
	public void modificarProfesor(String nombre, String ci,
			String direccion, String centroLaboral, String organismoCentro,
			float salario, CategoriaDocente categoriaDocente,
			CargoConsejo cargoConsejo, CategoriaCientifica categoriaCientifica) {

		Profesor profesor = buscarProfesor(ci);

		if (profesor != null) {



			profesor.setNombre(nombre);
			profesor.setDireccion(direccion);
			profesor.setCentroLaboral(centroLaboral);
			profesor.setOrganismoCentro(organismoCentro);
			profesor.setSalario(salario);
			profesor.setCategoriaDocente(categoriaDocente);
			profesor.setCargoConsejo(cargoConsejo);
			profesor.setCategoriaCientifica(categoriaCientifica);

		}
	}
  
	//Modificar Profesor
	public void modificarProfesor(String nombre, String ci,
			String direccion, String centroLaboral, String organismoCentro,
			float salario, CategoriaDocente categoriaDocente,
			CargoConsejo cargoConsejo, CategoriaCientifica categoriaCientifica, String id) {

		Profesor profesor = buscarProfesor(id);

		if (profesor != null) {



			profesor.setNombre(nombre);
			profesor.setCi(ci);
			profesor.setDireccion(direccion);
			profesor.setCentroLaboral(centroLaboral);
			profesor.setOrganismoCentro(organismoCentro);
			profesor.setSalario(salario);
			profesor.setCategoriaDocente(categoriaDocente);
			profesor.setCargoConsejo(cargoConsejo);
			profesor.setCategoriaCientifica(categoriaCientifica);

		}
	}

	//Buscar ID Profesor
	public Profesor buscarProfesor(String id) {
		Profesor pr=null;
		for (int i=0; i<profesores.size(); i++) {
			if (profesores.get(i).getId().equals(id)) {
				pr=profesores.get(i);
			}
		}

		return pr;
	}

	// CREAR NO DOCENTE

	public void crearNoDocente(String nombre, String ci, String direccion,
			AreaLaboral areaLaboral, float salario, String id) {

		if (!existeIdNoDocente(id)) {

			NoDocente nuevo = new NoDocente(nombre, ci, direccion,
					areaLaboral, salario, id);

			noDocentes.add(nuevo);
		}
	}

	//Eliminar NoDocente
	public void eliminarNoDocente(String id) {

		for (int i = 0; i < noDocentes.size(); i++) {

			if (noDocentes.get(i).getId().equals(id)) {
				noDocentes.remove(i);
				break;
			}
		}
	}
	// MODIFICAR NO DOCENTE

	public void modificarNoDocente(String nombre, String ci, String direccion,
			AreaLaboral areaLaboral, float salario, String id) {

		NoDocente noDocente = buscarNoDocente(id);

		if (noDocente != null) {

			noDocente.setNombre(nombre);
			noDocente.setCi(ci);
			noDocente.setDireccion(direccion);
			noDocente.setAreaLaboral(areaLaboral);
			noDocente.setSalario(salario);
		}
	}

	//Buscar ID NoDocente
	public NoDocente buscarNoDocente(String id) {
		NoDocente nD=null;
		for (int i=0; i<noDocentes.size(); i++) {
			if (noDocentes.get(i).getId().equals(id)) {
				nD=noDocentes.get(i);
			}
		}

		return nD;
	}

	// COMPROBAR ID DE PROFESOR

	public boolean existeIdProfesor(String id) {
		boolean valido = false;

		for (int i = 0; i < profesores.size(); i++) {
			if (profesores.get(i).getId().equals(id)) {
				valido = true;
				break;
			}
		}

		return valido;
	}

	// COMPROBAR ID DE NO DOCENTE

	public boolean existeIdNoDocente(String id) {
		boolean valido = false;

		for (int i = 0; i < noDocentes.size(); i++) {
			if (noDocentes.get(i).getId().equals(id)) {
				valido = true;
				break;
			}
		}
		return valido;
	}



	// CREAR PLAN DE ESTUDIO

	public void crearPlanEstudio(String id, String nombre) {

		if (existeIdPlanEstudio(id) == false) {

			PlanEstudio nuevo = new PlanEstudio(id, nombre);

			planesEstudio.add(nuevo);
		}
	}

	// BUSCAR PLAN DE ESTUDIO

	public PlanEstudio buscarPlanEstudio(String id) {

		PlanEstudio plan = null;

		for (int i = 0; i < planesEstudio.size(); i++) {

			if (planesEstudio.get(i).getId().equals(id)) {
				plan = planesEstudio.get(i);
				break;
			}
		}

		return plan;
	}

	// COMPROBAR ID
	public boolean existeIdPlanEstudio(String id) {

		boolean existe = false;

		for (int i = 0; i < planesEstudio.size(); i++) {

			if (planesEstudio.get(i).getId().equals(id)) {
				existe = true;
				break;
			}
		}

		return existe;
	}

	// MODIFICAR PLAN DE ESTUDIO

	public void modificarPlanEstudio(String id, String nombre) {

		PlanEstudio plan = buscarPlanEstudio(id);

		if (plan != null) {
			plan.setNombre(nombre);
		}
	}

	// ELIMINAR PLAN DE ESTUDIO

	public void eliminarPlanEstudio(String id) {

		for (int i = 0; i < planesEstudio.size(); i++) {

			if (planesEstudio.get(i).getId().equals(id)) {
				break;
			}
		}
	}
	// CREAR ASIGNATURA

		public void crearAsignatura(String nombre, AnnoAcademico anno,
		        Semestre semestre, int horasClase, String id) {

		if (existeIdAsignatura(id) == false) {

		        Asignatura nueva = new Asignatura(nombre, anno, semestre, horasClase, id);

			asignaturas.add(nueva);
		}
	}

	// BUSCAR ASIGNATURA

	public Asignatura buscarAsignatura(String id) {

		Asignatura asignatura = null;

		for (int i = 0; i < asignaturas.size(); i++) {

			if (asignaturas.get(i).getId().equals(id)) {
				asignatura = asignaturas.get(i);
				break;
			}
		}

		return asignatura;
	}

	// COMPROBAR ID

	public boolean existeIdAsignatura(String id) {

		boolean existe = false;

		for (int i = 0; i < asignaturas.size(); i++) {

			if (asignaturas.get(i).getId().equals(id)) {
				existe = true;
				break;
			}
		}

		return existe;
	}

	// MODIFICAR ASIGNATURA

		public void modificarAsignatura(String nombre, AnnoAcademico anno,
		        Semestre semestre, int horasClase, String id) {

		Asignatura asignatura = buscarAsignatura(id);

		if (asignatura != null) {

		        asignatura.setNombre(nombre);
		        asignatura.setAnno(anno);
		        asignatura.setSemestre(semestre);
		        asignatura.setHorasClase(horasClase);
		    }
		}
	}

	// ELIMINAR ASIGNATURA

	public void eliminarAsignatura(String id) {

		for (int i = 0; i < asignaturas.size(); i++) {

			if (asignaturas.get(i).getId().equals(id)) {
				asignaturas.remove(i);
				break;
			}
		}
	}
}













