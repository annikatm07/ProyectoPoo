import java.util.ArrayList;

import logica.entidades.*;
import logica.enumerados.*;
public class main {
//UN SOLO MAIN BORRAR LOS DE LOS JFRAME, SOLO LA OPANTALLA PRINCIPAL ES UN JFRAME,INICIALIZARLOS jframe

	public static void main(String[] args) throws Exception {

		Profesor profesor1 = new Profesor("Juan Perez", "99021200111", "Santa Catalina y Milagros", "Cujae", "MES",15000,CategoriaDocente.ASISTENTE,CargoConsejo.JEFE_DE_LABORATORIOS,CategoriaCientifica.NINGUNA);
		Profesor profesor2 = new Profesor("Maria Luisa", "99021201110", "Santa Catalina y Milagros", "Cujae", "MES",15000,CategoriaDocente.ASISTENTE,CargoConsejo.JEFE_DE_LABORATORIOS,CategoriaCientifica.NINGUNA);
		Asignatura a1 = new Asignatura("Programacion I", 1, 1 ,64);
		Asignatura a2 = new Asignatura("Matematica I", 1, 1 ,48);
		Asignatura a3 = new Asignatura("Matematica Discreta", 1, 1 ,34);
		Asignatura a4 = new Asignatura("Educacion Fisica I", 1, 1 ,22);
		Grupo g1 = new Grupo("A1", 1 , false, new ArrayList<Estudiante>());
		Grupo g2 = new Grupo("A2", 2 , false, new ArrayList<Estudiante>());
		PlanDocente PlanD1 = new PlanDocente(1, profesor1, a1, g1);
		PlanDocente PlanD2 = new PlanDocente(2, profesor2, a2, g1);
		PlanDocente PlanD3 = new PlanDocente(1, profesor1, a3, g2);
		PlanDocente PlanD4 = new PlanDocente(1, profesor2, a4, g2);

		FTC.getInstancia().agregarProfesor(profesor1);
		FTC.getInstancia().agregarProfesor(profesor2);
		FTC.getInstancia().agregarPlanDocente(PlanD1);
		FTC.getInstancia().agregarPlanDocente(PlanD2);
		FTC.getInstancia().agregarPlanDocente(PlanD3);
		FTC.getInstancia().agregarPlanDocente(PlanD4);

	}
}