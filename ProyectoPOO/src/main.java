import java.util.ArrayList;
import logica.entidades.*;
import logica.PlanDocProfesor;
import logica.enumerados.*;
public class main {

	public static void main(String[] args) {
		
		FTC ftc = new FTC();


		Profesor profesito = new Profesor("Juan Perez", "99021200111", "Santa Catalina y Milagros", "MES",15000,CategoriaDocente.ASISTENTE,CargoConsejo.JEFE_DE_LABORATORIOS,CategoriaCientifica.NINGUNA);
		Profesor profe = new Profesor("Maria Luisa", "99021201110", "Santa Catalina y Milagros", "MES",15000,CategoriaDocente.ASISTENTE,CargoConsejo.JEFE_DE_LABORATORIOS,CategoriaCientifica.NINGUNA);
		Asignatura a1 = new Asignatura("Programacion I", 1, 1 ,64);
		Asignatura a2 = new Asignatura("Matematica I", 1, 1 ,48);
		Asignatura a3 = new Asignatura("Matematica Discreta", 1, 1 ,34);
		Asignatura a4 = new Asignatura("Educacion Fisica I", 1, 1 ,22);
		Grupo g1 = new Grupo("A1", 1 , false, new ArrayList<Estudiante>());
		Grupo g2 = new Grupo("A2", 2 , false, new ArrayList<Estudiante>());
		PlanDocente PlanD1 = new PlanDocente(1, profesito, a1, g1);
		PlanDocente PlanD2 = new PlanDocente(2, profe, a2, g1);
		PlanDocente PlanD3 = new PlanDocente(1, profesito, a3, g2);
		PlanDocente PlanD4 = new PlanDocente(1, profe, a4, g2);

		ftc.agregarProfesor(profesito);
		ftc.agregarProfesor(profe);
		ftc.agregarPlanDocente(PlanD1);
		ftc.agregarPlanDocente(PlanD2);
		ftc.agregarPlanDocente(PlanD3);
		ftc.agregarPlanDocente(PlanD4);


		PlanDocProfesor reporte2 = new PlanDocProfesor();
		ArrayList<PlanDocente> resultado=reporte2.PlanDocentePorProfesor(profesito,ftc);
		for(int i=0;i<resultado.size(); i++){
			System.out.println("Planes Docentes encontrados:"+ resultado.get(i));
		}
	}


}