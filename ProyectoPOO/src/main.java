import interfaz.Pantalla_Inicial;

import java.awt.EventQueue;
import java.util.ArrayList;

import logica.entidades.Asignatura;
import logica.entidades.Estudiante;
import logica.entidades.Evaluacion;
import logica.entidades.FTC;
import logica.entidades.Grupo;
import logica.entidades.NoDocente;
import logica.entidades.PlanDocente;
import logica.entidades.PlanEstudio;
import logica.entidades.Profesor;
import logica.enumerados.AnnoAcademico;
import logica.enumerados.AreaLaboral;
import logica.enumerados.CargoConsejo;
import logica.enumerados.CategoriaCientifica;
import logica.enumerados.CategoriaDocente;
import logica.enumerados.EstadoAsignatura;
import logica.enumerados.Nota;
import logica.enumerados.Semestre;
public class main {


	public static void main(String[] args) {

		// PROFESORES

		Profesor p1 = new Profesor("Juan Perez", "99021200111", "Santa Catalina", "Cujae", "MES", 15000, CategoriaDocente.ASISTENTE, CargoConsejo.JEFE_DE_LABORATORIOS, CategoriaCientifica.NINGUNA,"1");
		Profesor p2 = new Profesor("Maria Luisa", "99021201110", "La Lisa", "Cujae", "MES", 16000, CategoriaDocente.INSTRUCTOR, CargoConsejo.SUBDIRECTOR_DE_INVESTIGACIONES_Y_POSGRADO, CategoriaCientifica.MASTER,"2");
		Profesor p3 = new Profesor("Carlos Rodriguez", "88031500121", "Vedado", "Cujae", "MES", 18000, CategoriaDocente.ASISTENTE, CargoConsejo.JEFE_DE_LABORATORIOS, CategoriaCientifica.NINGUNA,"3");
		Profesor p4 = new Profesor("Ana Fernandez", "90042000222", "Marianao", "Cujae", "MES", 17000, CategoriaDocente.ASISTENTE, CargoConsejo.JEFE_DE_LABORATORIOS, CategoriaCientifica.NINGUNA,"4");
		Profesor p5 = new Profesor("Luis Gonzalez", "85061000333", "Playa", "Cujae", "MES", 19000, CategoriaDocente.ASISTENTE, CargoConsejo.JEFE_DE_LABORATORIOS, CategoriaCientifica.DOCTOR,"5");
		Profesor p6 = new Profesor("Elena Martinez", "92071100444", "Centro Habana", "Cujae", "MES", 15500, CategoriaDocente.ASISTENTE, CargoConsejo.JEFE_DE_LABORATORIOS, CategoriaCientifica.NINGUNA,"6");
		Profesor p7 = new Profesor("Pedro Alvarez", "87081200555", "Boyeros", "Cujae", "MES", 16500, CategoriaDocente.INSTRUCTOR, CargoConsejo.JEFE_DE_LABORATORIOS, CategoriaCientifica.DOCTOR,"7");
		Profesor p8 = new Profesor("Laura Torres", "91092300666", "Arroyo Naranjo", "Cujae", "MES", 17500, CategoriaDocente.ASISTENTE, CargoConsejo.JEFE_DE_LABORATORIOS, CategoriaCientifica.NINGUNA,"8");
		Profesor p9 = new Profesor("Miguel Suarez", "86011400777", "Diez de Octubre", "Cujae", "MES", 18500, CategoriaDocente.ASISTENTE, CargoConsejo.JEFE_DE_LABORATORIOS, CategoriaCientifica.MASTER,"9");
		Profesor p10 = new Profesor("Sofia Ramirez", "93022500888", "Cerro", "Cujae", "MES", 15000, CategoriaDocente.PROFESOR_TITULAR, CargoConsejo.DIRECTOR, CategoriaCientifica.NINGUNA,"10");

		FTC.getInstancia().agregarProfesor(p1);
		FTC.getInstancia().agregarProfesor(p2);
		FTC.getInstancia().agregarProfesor(p3);
		FTC.getInstancia().agregarProfesor(p4);
		FTC.getInstancia().agregarProfesor(p5);
		FTC.getInstancia().agregarProfesor(p6);
		FTC.getInstancia().agregarProfesor(p7);
		FTC.getInstancia().agregarProfesor(p8);
		FTC.getInstancia().agregarProfesor(p9);
		FTC.getInstancia().agregarProfesor(p10);



		// ASIGNATURAS

		Asignatura a1 = new Asignatura("Programacion I",AnnoAcademico.PRIMERO, Semestre.PRIMER, 64,"as1");
		Asignatura a2 = new Asignatura("Matematica I", AnnoAcademico.PRIMERO, Semestre.PRIMER, 48,"as2");
		Asignatura a3 = new Asignatura("Matematica Discreta", AnnoAcademico.PRIMERO, Semestre.PRIMER, 34,"as3");
		Asignatura a4 = new Asignatura("Educacion Fisica I", AnnoAcademico.PRIMERO, Semestre.PRIMER, 22,"as4");
		Asignatura a5 = new Asignatura("Introduccion a la Informatica", AnnoAcademico.PRIMERO, Semestre.SEGUNDO, 48,"as5");
		Asignatura a6 = new Asignatura("Programacion II", AnnoAcademico.PRIMERO, Semestre.SEGUNDO, 64,"as6");
		Asignatura a7 = new Asignatura("Algebra", AnnoAcademico.PRIMERO, Semestre.SEGUNDO, 48,"as7");
		Asignatura a8 = new Asignatura("Fisica I", AnnoAcademico.PRIMERO, Semestre.SEGUNDO, 48,"as8");
		Asignatura a9 = new Asignatura("Programacion III", AnnoAcademico.SEGUNDO, Semestre.PRIMER, 64,"as9");
		Asignatura a10 = new Asignatura("Base de Datos", AnnoAcademico.SEGUNDO, Semestre.PRIMER, 64,"as1o");
		Asignatura a11 = new Asignatura("Estructuras de Datos", AnnoAcademico.SEGUNDO, Semestre.PRIMER, 48,"as11");
		Asignatura a12 = new Asignatura("Sistemas Operativos", AnnoAcademico.SEGUNDO, Semestre.SEGUNDO, 48,"as12");
		Asignatura a13 = new Asignatura("Ingenieria de Software", AnnoAcademico.TERCERO, Semestre.PRIMER, 64,"as13");
		Asignatura a14 = new Asignatura("Redes de Computadoras", AnnoAcademico.TERCERO, Semestre.PRIMER, 48,"as14");
		Asignatura a15 = new Asignatura("Inteligencia Artificial", AnnoAcademico.CUARTO, Semestre.SEGUNDO, 64,"as15");
		Asignatura a16 = new Asignatura("Arquitectura de Computadoras", AnnoAcademico.CUARTO, Semestre.PRIMER, 64,"as16");
		Asignatura a17 = new Asignatura("Seguridad Informatica", AnnoAcademico.CUARTO, Semestre.SEGUNDO, 48,"as17");
		Asignatura a18 = new Asignatura("Gestion de Proyectos Informaticos", AnnoAcademico.CUARTO, Semestre.PRIMER, 48,"as18");
		Asignatura a19 = new Asignatura("Auditoria Informatica", AnnoAcademico.CUARTO, Semestre.SEGUNDO, 48,"as19");
		Asignatura a20 = new Asignatura("Inteligencia de Negocios", AnnoAcademico.QUINTO, Semestre.SEGUNDO, 64,"as20");
		Asignatura a21 = new Asignatura("Practica Profesional", AnnoAcademico.SEXTO, Semestre.SEGUNDO, 96,"as21");

		// REGISTRAR TODAS LAS ASIGNATURAS

		FTC.getInstancia().agregarAsignatura(a1);
		FTC.getInstancia().agregarAsignatura(a2);
		FTC.getInstancia().agregarAsignatura(a3);
		FTC.getInstancia().agregarAsignatura(a4);
		FTC.getInstancia().agregarAsignatura(a5);
		FTC.getInstancia().agregarAsignatura(a6);
		FTC.getInstancia().agregarAsignatura(a7);
		FTC.getInstancia().agregarAsignatura(a8);
		FTC.getInstancia().agregarAsignatura(a9);
		FTC.getInstancia().agregarAsignatura(a10);
		FTC.getInstancia().agregarAsignatura(a11);
		FTC.getInstancia().agregarAsignatura(a12);
		FTC.getInstancia().agregarAsignatura(a13);
		FTC.getInstancia().agregarAsignatura(a14);
		FTC.getInstancia().agregarAsignatura(a15);
		FTC.getInstancia().agregarAsignatura(a16);
		FTC.getInstancia().agregarAsignatura(a17);
		FTC.getInstancia().agregarAsignatura(a18);
		FTC.getInstancia().agregarAsignatura(a19);
		FTC.getInstancia().agregarAsignatura(a20);
		FTC.getInstancia().agregarAsignatura(a21);
		// PLANES DE ESTUDIO

		// PRIMER AÑO
		ArrayList<Asignatura> asignaturas1 = new ArrayList<Asignatura>();
		asignaturas1.add(a1);
		asignaturas1.add(a2);
		asignaturas1.add(a3);
		asignaturas1.add(a4);
		asignaturas1.add(a5);
		asignaturas1.add(a6);
		asignaturas1.add(a7);
		asignaturas1.add(a8);

		//PLAN DE ESTUDIO

		PlanEstudio pe1 = new PlanEstudio("1", "Plan de estudio 1er año");
		PlanEstudio pe2 = new PlanEstudio("2", "Plan de estudio 2do año");
		PlanEstudio pe3 = new PlanEstudio("3", "Plan de estudio 3er año");
		PlanEstudio pe4 = new PlanEstudio("4", "Plan de estudio 4to año");
		PlanEstudio pe5 = new PlanEstudio("5", "Plan de estudio 5to año");
		PlanEstudio pe6 = new PlanEstudio("6", "Plan de estudio 6to año");
		
		FTC.getInstancia().agregarPlanEstudio(pe1);
		FTC.getInstancia().agregarPlanEstudio(pe2);
		FTC.getInstancia().agregarPlanEstudio(pe3);
		FTC.getInstancia().agregarPlanEstudio(pe4);
		FTC.getInstancia().agregarPlanEstudio(pe5);
		FTC.getInstancia().agregarPlanEstudio(pe6);

		//PRIMER AÑO
		pe1.agregarAsignatura(a1);
		pe1.agregarAsignatura(a2);
		pe1.agregarAsignatura(a3);
		pe1.agregarAsignatura(a4);
		pe1.agregarAsignatura(a5);
		pe1.agregarAsignatura(a6);
		pe1.agregarAsignatura(a7);
		pe1.agregarAsignatura(a8);

		//SEGUNDO AÑO
		pe2.agregarAsignatura(a9);
		pe2.agregarAsignatura(a10);
		pe2.agregarAsignatura(a11);
		pe2.agregarAsignatura(a12);

		//TERCER AÑO
		pe3.agregarAsignatura(a13);
		pe3.agregarAsignatura(a14);

		//CUARTO AÑO
		pe4.agregarAsignatura(a15);
		pe4.agregarAsignatura(a16);
		pe4.agregarAsignatura(a17);
		pe4.agregarAsignatura(a18);
		pe4.agregarAsignatura(a19);

		//QUINTO AÑO
		pe5.agregarAsignatura(a20);

		//SEXTO AÑO
		pe6.agregarAsignatura(a21);
		
		
		// ESTUDIANTES Y SUS EVALUACIONES
		
		// ESTUDIANTE 1
		Estudiante e1 = new Estudiante("Daniel Perez", "05010100111", "La Lisa", "ETECSA", AnnoAcademico.PRIMERO, "MINCOM");

		e1.getEvaluaciones().add(new Evaluacion(Nota.TRES, Nota.CINCO, EstadoAsignatura.NORMAL, a1));
		e1.getEvaluaciones().add(new Evaluacion(Nota.CUATRO, Nota.CINCO, EstadoAsignatura.NORMAL, a2));
		e1.getEvaluaciones().add(new Evaluacion(Nota.CINCO, Nota.CINCO, EstadoAsignatura.NORMAL, a3));


		// ESTUDIANTE 2
		Estudiante e2 = new Estudiante("Laura Garcia", "05020200222", "Playa", "CUPET", AnnoAcademico.PRIMERO, "MINEM");

		e2.getEvaluaciones().add(new Evaluacion(Nota.DOS, Nota.CUATRO, EstadoAsignatura.NORMAL, a1));
		e2.getEvaluaciones().add(new Evaluacion(Nota.CINCO, Nota.NE, EstadoAsignatura.NORMAL, a2));
		e2.getEvaluaciones().add(new Evaluacion(Nota.CUATRO, Nota.CUATRO, EstadoAsignatura.NORMAL, a3));


		// ESTUDIANTE 3
		Estudiante e3 = new Estudiante("Andres Lopez", "05030300333", "Vedado", "Correos", AnnoAcademico.PRIMERO, "MINCOM");

		e3.getEvaluaciones().add(new Evaluacion(Nota.CUATRO, Nota.CUATRO, EstadoAsignatura.NORMAL, a1));
		e3.getEvaluaciones().add(new Evaluacion(Nota.TRES, Nota.CINCO, EstadoAsignatura.NORMAL, a2));
		e3.getEvaluaciones().add(new Evaluacion(Nota.DOS, Nota.TRES, EstadoAsignatura.ARRASTRE, a4));


		// ESTUDIANTE 4
		Estudiante e4 = new Estudiante("Camila Torres", "05040400444", "Marianao", "ETECSA", AnnoAcademico.SEGUNDO, "MINCOM");

		e4.getEvaluaciones().add(new Evaluacion(Nota.NE, Nota.CINCO, EstadoAsignatura.NORMAL, a1));
		e4.getEvaluaciones().add(new Evaluacion(Nota.NE, Nota.NE, EstadoAsignatura.ABONADA, a2));
		e4.getEvaluaciones().add(new Evaluacion(Nota.TRES, Nota.CUATRO, EstadoAsignatura.NORMAL, a3));


		// ESTUDIANTE 5
		Estudiante e5 = new Estudiante("Roberto Diaz", "04050500555", "Cerro", "CUPET", AnnoAcademico.SEGUNDO, "MINEM");

		e5.getEvaluaciones().add(new Evaluacion(Nota.CUATRO, Nota.CINCO, EstadoAsignatura.NORMAL, a9));
		e5.getEvaluaciones().add(new Evaluacion(Nota.TRES, Nota.CUATRO, EstadoAsignatura.NORMAL, a10));
		e5.getEvaluaciones().add(new Evaluacion(Nota.CINCO, Nota.CINCO, EstadoAsignatura.NORMAL, a11));


		// ESTUDIANTE 6
		Estudiante e6 = new Estudiante("Valeria Cruz", "04060600666", "Playa", "Correos", AnnoAcademico.SEGUNDO, "MINCOM");

		e6.getEvaluaciones().add(new Evaluacion(Nota.DOS, Nota.CINCO, EstadoAsignatura.NORMAL, a9));
		e6.getEvaluaciones().add(new Evaluacion(Nota.CINCO, Nota.NE, EstadoAsignatura.NORMAL, a10));
		e6.getEvaluaciones().add(new Evaluacion(Nota.CUATRO, Nota.CUATRO, EstadoAsignatura.NORMAL, a11));


		// ESTUDIANTE 7
		Estudiante e7 = new Estudiante("David Morales", "04070700777", "Boyeros", "ETECSA", AnnoAcademico.TERCERO, "MINCOM");

		e7.getEvaluaciones().add(new Evaluacion(Nota.DOS, Nota.DOS, EstadoAsignatura.ARRASTRE, a9));
		e7.getEvaluaciones().add(new Evaluacion(Nota.NE, Nota.NE, EstadoAsignatura.ABONADA, a10));
		e7.getEvaluaciones().add(new Evaluacion(Nota.DOS, Nota.TRES, EstadoAsignatura.ARRASTRE, a12));


		// ESTUDIANTE 8
		Estudiante e8 = new Estudiante("Isabel Castro", "04080800888", "Centro Habana", "CUPET", AnnoAcademico.TERCERO, "MINEM");

		e8.getEvaluaciones().add(new Evaluacion(Nota.DOS, Nota.TRES, EstadoAsignatura.ARRASTRE, a9));
		e8.getEvaluaciones().add(new Evaluacion(Nota.CUATRO, Nota.CUATRO, EstadoAsignatura.NORMAL, a10));
		e8.getEvaluaciones().add(new Evaluacion(Nota.TRES, Nota.CINCO, EstadoAsignatura.NORMAL, a11));


		// ESTUDIANTE 9
		Estudiante e9 = new Estudiante("Javier Ruiz", "03090900999", "La Lisa", "Correos", AnnoAcademico.TERCERO, "MINCOM");

		e9.getEvaluaciones().add(new Evaluacion(Nota.CINCO, Nota.CINCO, EstadoAsignatura.NORMAL, a13));
		e9.getEvaluaciones().add(new Evaluacion(Nota.TRES, Nota.CINCO, EstadoAsignatura.NORMAL, a14));
		e9.getEvaluaciones().add(new Evaluacion(Nota.CUATRO, Nota.CUATRO, EstadoAsignatura.NORMAL, a15));


		// ESTUDIANTE 10
		Estudiante e10 = new Estudiante("Claudia Leon", "03101000101", "Playa", "ETECSA", AnnoAcademico.CUARTO, "MINCOM");

		e10.getEvaluaciones().add(new Evaluacion(Nota.TRES, Nota.CUATRO, EstadoAsignatura.NORMAL, a13));
		e10.getEvaluaciones().add(new Evaluacion(Nota.NE, Nota.CUATRO, EstadoAsignatura.NORMAL, a14));
		e10.getEvaluaciones().add(new Evaluacion(Nota.DOS, Nota.CINCO, EstadoAsignatura.NORMAL, a15));


		// ESTUDIANTE 11
		Estudiante e11 = new Estudiante("Fernando Vega", "03111100202", "Marianao", "CUPET", AnnoAcademico.CUARTO, "MINEM");

		e11.getEvaluaciones().add(new Evaluacion(Nota.DOS, Nota.CINCO, EstadoAsignatura.NORMAL, a13));
		e11.getEvaluaciones().add(new Evaluacion(Nota.NE, Nota.NE, EstadoAsignatura.ABONADA, a14));
		e11.getEvaluaciones().add(new Evaluacion(Nota.TRES, Nota.TRES, EstadoAsignatura.NORMAL, a15));


		// ESTUDIANTE 12
		Estudiante e12 = new Estudiante("Patricia Rojas", "03121200303", "Vedado", "Correos", AnnoAcademico.CUARTO, "MINCOM");

		e12.getEvaluaciones().add(new Evaluacion(Nota.CUATRO, Nota.CUATRO, EstadoAsignatura.NORMAL, a13));
		e12.getEvaluaciones().add(new Evaluacion(Nota.DOS, Nota.TRES, EstadoAsignatura.ARRASTRE, a14));
		e12.getEvaluaciones().add(new Evaluacion(Nota.CINCO, Nota.CINCO, EstadoAsignatura.NORMAL, a15));


		// ESTUDIANTE 13
		Estudiante e13 = new Estudiante("Alejandro Gil", "02131300404", "Cerro", "ETECSA", AnnoAcademico.CUARTO, "MINCOM");

		e13.getEvaluaciones().add(new Evaluacion(Nota.TRES, Nota.CINCO, EstadoAsignatura.NORMAL, a16));
		e13.getEvaluaciones().add(new Evaluacion(Nota.CUATRO, Nota.CINCO, EstadoAsignatura.NORMAL, a17));
		e13.getEvaluaciones().add(new Evaluacion(Nota.CINCO, Nota.CINCO, EstadoAsignatura.NORMAL, a18));


		// ESTUDIANTE 14
		Estudiante e14 = new Estudiante("Beatriz Soto", "02141400505", "Boyeros", "CUPET", AnnoAcademico.QUINTO, "MINEM");

		e14.getEvaluaciones().add(new Evaluacion(Nota.DOS, Nota.CUATRO, EstadoAsignatura.NORMAL, a16));
		e14.getEvaluaciones().add(new Evaluacion(Nota.CINCO, Nota.NE, EstadoAsignatura.NORMAL, a17));
		e14.getEvaluaciones().add(new Evaluacion(Nota.TRES, Nota.CUATRO, EstadoAsignatura.NORMAL, a18));


		// ESTUDIANTE 15
		Estudiante e15 = new Estudiante("Ricardo Mena", "02151500606", "Playa", "Correos", AnnoAcademico.QUINTO, "MINCOM");

		e15.getEvaluaciones().add(new Evaluacion(Nota.NE, Nota.NE, EstadoAsignatura.ABONADA, a16));
		e15.getEvaluaciones().add(new Evaluacion(Nota.TRES, Nota.TRES, EstadoAsignatura.NORMAL, a17));
		e15.getEvaluaciones().add(new Evaluacion(Nota.DOS, Nota.TRES, EstadoAsignatura.ARRASTRE, a19));


		// ESTUDIANTE 16
		Estudiante e16 = new Estudiante("Natalia Rey", "02161600707", "La Lisa", "ETECSA", AnnoAcademico.QUINTO, "MINCOM");

		e16.getEvaluaciones().add(new Evaluacion(Nota.DOS, Nota.TRES, EstadoAsignatura.ARRASTRE, a16));
		e16.getEvaluaciones().add(new Evaluacion(Nota.CUATRO, Nota.CUATRO, EstadoAsignatura.NORMAL, a17));
		e16.getEvaluaciones().add(new Evaluacion(Nota.TRES, Nota.CINCO, EstadoAsignatura.NORMAL, a18));


		// ESTUDIANTE 17
		Estudiante e17 = new Estudiante("Oscar Perez", "05171700808", "Vedado", "CUPET", AnnoAcademico.QUINTO, "MINEM");

		e17.getEvaluaciones().add(new Evaluacion(Nota.DOS, Nota.TRES, EstadoAsignatura.ARRASTRE, a1));
		e17.getEvaluaciones().add(new Evaluacion(Nota.CINCO, Nota.CINCO, EstadoAsignatura.NORMAL, a2));
		e17.getEvaluaciones().add(new Evaluacion(Nota.TRES, Nota.CINCO, EstadoAsignatura.NORMAL, a3));


		// ESTUDIANTE 18
		Estudiante e18 = new Estudiante("Diana Flores", "05181800909", "Cerro", "Correos", AnnoAcademico.QUINTO, "MINCOM");

		e18.getEvaluaciones().add(new Evaluacion(Nota.TRES, Nota.CUATRO, EstadoAsignatura.NORMAL, a1));
		e18.getEvaluaciones().add(new Evaluacion(Nota.CUATRO, Nota.NE, EstadoAsignatura.NORMAL, a2));
		e18.getEvaluaciones().add(new Evaluacion(Nota.NE, Nota.NE, EstadoAsignatura.ABONADA, a4));


		// ESTUDIANTE 19
		Estudiante e19 = new Estudiante("Manuel Herrera", "05191900110", "Marianao", "ETECSA", AnnoAcademico.SEXTO, "MINCOM");

		e19.getEvaluaciones().add(new Evaluacion(Nota.CINCO, Nota.CINCO, EstadoAsignatura.NORMAL, a1));
		e19.getEvaluaciones().add(new Evaluacion(Nota.DOS, Nota.CINCO, EstadoAsignatura.NORMAL, a2));
		e19.getEvaluaciones().add(new Evaluacion(Nota.CUATRO, Nota.CUATRO, EstadoAsignatura.NORMAL, a3));


		// ESTUDIANTE 20
		Estudiante e20 = new Estudiante("Gabriela Ramos", "05202000220", "Playa", "CUPET", AnnoAcademico.SEXTO, "MINEM");

		e20.getEvaluaciones().add(new Evaluacion(Nota.NE, Nota.NE, EstadoAsignatura.ABONADA, a1));
		e20.getEvaluaciones().add(new Evaluacion(Nota.TRES, Nota.TRES, EstadoAsignatura.NORMAL, a2));
		e20.getEvaluaciones().add(new Evaluacion(Nota.DOS, Nota.CUATRO, EstadoAsignatura.NORMAL, a3));


		FTC.getInstancia().agregarEstudiante(e1);
		FTC.getInstancia().agregarEstudiante(e2);
		FTC.getInstancia().agregarEstudiante(e3);
		FTC.getInstancia().agregarEstudiante(e4);
		FTC.getInstancia().agregarEstudiante(e5);
		FTC.getInstancia().agregarEstudiante(e6);
		FTC.getInstancia().agregarEstudiante(e7);
		FTC.getInstancia().agregarEstudiante(e8);
		FTC.getInstancia().agregarEstudiante(e9);
		FTC.getInstancia().agregarEstudiante(e10);
		FTC.getInstancia().agregarEstudiante(e11);
		FTC.getInstancia().agregarEstudiante(e12);
		FTC.getInstancia().agregarEstudiante(e13);
		FTC.getInstancia().agregarEstudiante(e14);
		FTC.getInstancia().agregarEstudiante(e15);
		FTC.getInstancia().agregarEstudiante(e16);
		FTC.getInstancia().agregarEstudiante(e17);
		FTC.getInstancia().agregarEstudiante(e18);
		FTC.getInstancia().agregarEstudiante(e19);
		FTC.getInstancia().agregarEstudiante(e20);


		// GRUPOS

		// PRIMER AÑO
		ArrayList<Estudiante> lista1 = new ArrayList<Estudiante>();
		lista1.add(e1);
		lista1.add(e2);
		lista1.add(e3);

		// SEGUNDO AÑO
		ArrayList<Estudiante> lista2 = new ArrayList<Estudiante>();
		lista2.add(e4);
		lista2.add(e5);
		lista2.add(e6);

		// TERCER AÑO
		ArrayList<Estudiante> lista3 = new ArrayList<Estudiante>();
		lista3.add(e7);
		lista3.add(e8);
		lista3.add(e9);

		// CUARTO AÑO
		ArrayList<Estudiante> lista4 = new ArrayList<Estudiante>();
		lista4.add(e10);
		lista4.add(e11);
		lista4.add(e12);
		lista4.add(e13);

		// QUINTO AÑO
		ArrayList<Estudiante> lista5 = new ArrayList<Estudiante>();
		lista5.add(e14);
		lista5.add(e15);
		lista5.add(e16);
		lista5.add(e17);
		lista5.add(e18);

		// SEXTO AÑO
		ArrayList<Estudiante> lista6 = new ArrayList<Estudiante>();
		lista6.add(e19);
		lista6.add(e20);

		Grupo g1 = new Grupo("A1", AnnoAcademico.PRIMERO, false, lista1);
		Grupo g2 = new Grupo("A2", AnnoAcademico.SEGUNDO, false, lista2);
		Grupo g3 = new Grupo("A3", AnnoAcademico.TERCERO, false, lista3);
		Grupo g4 = new Grupo("A4", AnnoAcademico.CUARTO, false, lista4);
		Grupo g5 = new Grupo("A5", AnnoAcademico.QUINTO, false, lista5);
		Grupo g6 = new Grupo("A6", AnnoAcademico.SEXTO, true, lista6);

		FTC.getInstancia().agregarGrupo(g1);
		FTC.getInstancia().agregarGrupo(g2);
		FTC.getInstancia().agregarGrupo(g3);
		FTC.getInstancia().agregarGrupo(g4);
		FTC.getInstancia().agregarGrupo(g5);
		FTC.getInstancia().agregarGrupo(g6);


		// PLANES DOCENTES

		// PRIMER AÑO
		FTC.getInstancia().agregarPlanDocente(new PlanDocente(Semestre.PRIMER, p1, a1, g1));
		FTC.getInstancia().agregarPlanDocente(new PlanDocente(Semestre.PRIMER, p2, a2, g1));
		FTC.getInstancia().agregarPlanDocente(new PlanDocente(Semestre.PRIMER, p3, a3, g1));
		FTC.getInstancia().agregarPlanDocente(new PlanDocente(Semestre.PRIMER, p4, a4, g1));
		FTC.getInstancia().agregarPlanDocente(new PlanDocente(Semestre.SEGUNDO, p5, a5, g1));
		FTC.getInstancia().agregarPlanDocente(new PlanDocente(Semestre.SEGUNDO, p6, a6, g1));
		FTC.getInstancia().agregarPlanDocente(new PlanDocente(Semestre.SEGUNDO, p7, a7, g1));
		FTC.getInstancia().agregarPlanDocente(new PlanDocente(Semestre.SEGUNDO, p8, a8, g1));

		// SEGUNDO AÑO
		FTC.getInstancia().agregarPlanDocente(new PlanDocente(Semestre.PRIMER, p9, a9, g2));
		FTC.getInstancia().agregarPlanDocente(new PlanDocente(Semestre.PRIMER, p10, a10, g2));
		FTC.getInstancia().agregarPlanDocente(new PlanDocente(Semestre.PRIMER, p1, a11, g2));
		FTC.getInstancia().agregarPlanDocente(new PlanDocente(Semestre.SEGUNDO, p2, a12, g2));

		// TERCER AÑO
		FTC.getInstancia().agregarPlanDocente(new PlanDocente(Semestre.PRIMER, p3, a13, g3));
		FTC.getInstancia().agregarPlanDocente(new PlanDocente(Semestre.PRIMER, p4, a14, g3));

		// CUARTO AÑO
		FTC.getInstancia().agregarPlanDocente(new PlanDocente(Semestre.PRIMER, p5, a16, g4));
		FTC.getInstancia().agregarPlanDocente(new PlanDocente(Semestre.PRIMER, p6, a18, g4));
		FTC.getInstancia().agregarPlanDocente(new PlanDocente(Semestre.SEGUNDO, p7, a15, g4));
		FTC.getInstancia().agregarPlanDocente(new PlanDocente(Semestre.SEGUNDO, p8, a17, g4));
		FTC.getInstancia().agregarPlanDocente(new PlanDocente(Semestre.SEGUNDO, p9, a19, g4));

		// QUINTO AÑO
		FTC.getInstancia().agregarPlanDocente(new PlanDocente(Semestre.SEGUNDO, p10, a20, g5));

		// SEXTO AÑO
		FTC.getInstancia().agregarPlanDocente(new PlanDocente(Semestre.SEGUNDO, p1, a21, g6));

		// NO DOCENTES

		NoDocente nd1 = new NoDocente("Roberto Diaz", "85031500121", "La Lisa", AreaLaboral.SECRETARIA_DOCENTE, 12000,"1");
		NoDocente nd2 = new NoDocente("Carmen Lopez", "92072100234", "Playa", AreaLaboral.BIBLIOTECA, 11500,"2");
		NoDocente nd3 = new NoDocente("Manuel Gonzalez", "78041200345", "Marianao", AreaLaboral.LABORATORIO, 13000,"3");
		NoDocente nd4 = new NoDocente("Teresa Martinez", "88092600456", "Centro Habana", AreaLaboral.SECRETARIA_DOCENTE, 12500,"4");
		NoDocente nd5 = new NoDocente("Jorge Alvarez", "95010800567", "Boyeros", AreaLaboral.BIBLIOTECA, 11000,"5");
		NoDocente nd6 = new NoDocente("Beatriz Fernandez", "90050300678", "Cerro", AreaLaboral.LABORATORIO, 13500,"6");
		NoDocente nd7 = new NoDocente("Ramon Perez", "87061400789", "Vedado", AreaLaboral.SECRETARIA_DOCENTE, 12800,"7");
		NoDocente nd8 = new NoDocente("Isabel Torres", "91082700890", "Arroyo Naranjo", AreaLaboral.BIBLIOTECA, 11800,"8");
		NoDocente nd9 = new NoDocente("Eduardo Suarez", "86021900901", "Diez de Octubre", AreaLaboral.LABORATORIO, 13200,"9");
		NoDocente nd10 = new NoDocente("Marta Ramirez", "93043001012", "Plaza", AreaLaboral.SECRETARIA_DOCENTE, 12200,"10");

		FTC.getInstancia().agregarNoDocente(nd1);
		FTC.getInstancia().agregarNoDocente(nd2);
		FTC.getInstancia().agregarNoDocente(nd3);
		FTC.getInstancia().agregarNoDocente(nd4);
		FTC.getInstancia().agregarNoDocente(nd5);
		FTC.getInstancia().agregarNoDocente(nd6);
		FTC.getInstancia().agregarNoDocente(nd7);
		FTC.getInstancia().agregarNoDocente(nd8);
		FTC.getInstancia().agregarNoDocente(nd9);
		FTC.getInstancia().agregarNoDocente(nd10);


		// ABRIR LA INTERFAZ PRINCIPAL

		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					Pantalla_Inicial frame = new Pantalla_Inicial();
					frame.setLocationRelativeTo(null);
					frame.setVisible(true);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});


	}

}
