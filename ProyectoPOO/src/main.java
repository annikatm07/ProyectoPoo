import java.util.ArrayList;

import java.awt.EventQueue;
import java.util.ArrayList;

import logica.entidades.*;
import interfaz.Pantalla_Principal;

import logica.entidades.*;
import logica.enumerados.*;
public class main {
//UN SOLO MAIN BORRAR LOS DE LOS JFRAME, SOLO LA OPANTALLA PRINCIPAL ES UN JFRAME,INICIALIZARLOS jframe

public static void main(String[] args) {

    // PROFESORES

    Profesor p1 = new Profesor("Juan Perez", "99021200111", "Santa Catalina", "Cujae", "MES", 15000, CategoriaDocente.ASISTENTE, CargoConsejo.JEFE_DE_LABORATORIOS, CategoriaCientifica.NINGUNA);
    Profesor p2 = new Profesor("Maria Luisa", "99021201110", "La Lisa", "Cujae", "MES", 16000, CategoriaDocente.ASISTENTE, CargoConsejo.JEFE_DE_LABORATORIOS, CategoriaCientifica.NINGUNA);
    Profesor p3 = new Profesor("Carlos Rodriguez", "88031500121", "Vedado", "Cujae", "MES", 18000, CategoriaDocente.ASISTENTE, CargoConsejo.JEFE_DE_LABORATORIOS, CategoriaCientifica.NINGUNA);
    Profesor p4 = new Profesor("Ana Fernandez", "90042000222", "Marianao", "Cujae", "MES", 17000, CategoriaDocente.ASISTENTE, CargoConsejo.JEFE_DE_LABORATORIOS, CategoriaCientifica.NINGUNA);
    Profesor p5 = new Profesor("Luis Gonzalez", "85061000333", "Playa", "Cujae", "MES", 19000, CategoriaDocente.ASISTENTE, CargoConsejo.JEFE_DE_LABORATORIOS, CategoriaCientifica.NINGUNA);
    Profesor p6 = new Profesor("Elena Martinez", "92071100444", "Centro Habana", "Cujae", "MES", 15500, CategoriaDocente.ASISTENTE, CargoConsejo.JEFE_DE_LABORATORIOS, CategoriaCientifica.NINGUNA);
    Profesor p7 = new Profesor("Pedro Alvarez", "87081200555", "Boyeros", "Cujae", "MES", 16500, CategoriaDocente.ASISTENTE, CargoConsejo.JEFE_DE_LABORATORIOS, CategoriaCientifica.NINGUNA);
    Profesor p8 = new Profesor("Laura Torres", "91092300666", "Arroyo Naranjo", "Cujae", "MES", 17500, CategoriaDocente.ASISTENTE, CargoConsejo.JEFE_DE_LABORATORIOS, CategoriaCientifica.NINGUNA);
    Profesor p9 = new Profesor("Miguel Suarez", "86011400777", "Diez de Octubre", "Cujae", "MES", 18500, CategoriaDocente.ASISTENTE, CargoConsejo.JEFE_DE_LABORATORIOS, CategoriaCientifica.NINGUNA);
    Profesor p10 = new Profesor("Sofia Ramirez", "93022500888", "Cerro", "Cujae", "MES", 15000, CategoriaDocente.ASISTENTE, CargoConsejo.JEFE_DE_LABORATORIOS, CategoriaCientifica.NINGUNA);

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


    // ESTUDIANTES

    Estudiante e1 = new Estudiante("Daniel Perez", "05010100111", "La Lisa", "ETECSA", 1, "MINCOM");
    Estudiante e2 = new Estudiante("Laura Garcia", "05020200222", "Playa", "CUPET", 1, "MINEM");
    Estudiante e3 = new Estudiante("Andres Lopez", "05030300333", "Vedado", "Correos", 1, "MINCOM");
    Estudiante e4 = new Estudiante("Camila Torres", "05040400444", "Marianao", "ETECSA", 1, "MINCOM");
    Estudiante e5 = new Estudiante("Roberto Diaz", "04050500555", "Cerro", "CUPET", 2, "MINEM");
    Estudiante e6 = new Estudiante("Valeria Cruz", "04060600666", "Playa", "Correos", 2, "MINCOM");
    Estudiante e7 = new Estudiante("David Morales", "04070700777", "Boyeros", "ETECSA", 2, "MINCOM");
    Estudiante e8 = new Estudiante("Isabel Castro", "04080800888", "Centro Habana", "CUPET", 2, "MINEM");
    Estudiante e9 = new Estudiante("Javier Ruiz", "03090900999", "La Lisa", "Correos", 3, "MINCOM");
    Estudiante e10 = new Estudiante("Claudia Leon", "03101000101", "Playa", "ETECSA", 3, "MINCOM");
    Estudiante e11 = new Estudiante("Fernando Vega", "03111100202", "Marianao", "CUPET", 3, "MINEM");
    Estudiante e12 = new Estudiante("Patricia Rojas", "03121200303", "Vedado", "Correos", 3, "MINCOM");
    Estudiante e13 = new Estudiante("Alejandro Gil", "02131300404", "Cerro", "ETECSA", 4, "MINCOM");
    Estudiante e14 = new Estudiante("Beatriz Soto", "02141400505", "Boyeros", "CUPET", 4, "MINEM");
    Estudiante e15 = new Estudiante("Ricardo Mena", "02151500606", "Playa", "Correos", 4, "MINCOM");
    Estudiante e16 = new Estudiante("Natalia Rey", "02161600707", "La Lisa", "ETECSA", 4, "MINCOM");
    Estudiante e17 = new Estudiante("Oscar Perez", "05171700808", "Vedado", "CUPET", 1, "MINEM");
    Estudiante e18 = new Estudiante("Diana Flores", "05181800909", "Cerro", "Correos", 1, "MINCOM");
    Estudiante e19 = new Estudiante("Manuel Herrera", "05191900110", "Marianao", "ETECSA", 1, "MINCOM");
    Estudiante e20 = new Estudiante("Gabriela Ramos", "05202000220", "Playa", "CUPET", 1, "MINEM");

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

    ArrayList<Estudiante> lista1 = new ArrayList<Estudiante>();
    lista1.add(e1);
    lista1.add(e2);
    lista1.add(e3);
    lista1.add(e4);

    ArrayList<Estudiante> lista2 = new ArrayList<Estudiante>();
    lista2.add(e5);
    lista2.add(e6);
    lista2.add(e7);
    lista2.add(e8);

    ArrayList<Estudiante> lista3 = new ArrayList<Estudiante>();
    lista3.add(e9);
    lista3.add(e10);
    lista3.add(e11);
    lista3.add(e12);

    ArrayList<Estudiante> lista4 = new ArrayList<Estudiante>();
    lista4.add(e13);
    lista4.add(e14);
    lista4.add(e15);
    lista4.add(e16);

    ArrayList<Estudiante> lista5 = new ArrayList<Estudiante>();
    lista5.add(e17);
    lista5.add(e18);
    lista5.add(e19);
    lista5.add(e20);

    Grupo g1 = new Grupo("A1", 1, false, lista1);
    Grupo g2 = new Grupo("A2", 2, false, lista2);
    Grupo g3 = new Grupo("A3", 3, false, lista3);
    Grupo g4 = new Grupo("A4", 4, false, lista4);
    Grupo g5 = new Grupo("A5", 1, true, lista5);

    FTC.getInstancia().agregarGrupo(g1);
    FTC.getInstancia().agregarGrupo(g2);
    FTC.getInstancia().agregarGrupo(g3);
    FTC.getInstancia().agregarGrupo(g4);
    FTC.getInstancia().agregarGrupo(g5);


    // ASIGNATURAS

    Asignatura a1 = new Asignatura("Programacion I", 1, 1, 64);
    Asignatura a2 = new Asignatura("Matematica I", 1, 1, 48);
    Asignatura a3 = new Asignatura("Matematica Discreta", 1, 1, 34);
    Asignatura a4 = new Asignatura("Educacion Fisica I", 1, 1, 22);
    Asignatura a5 = new Asignatura("Introduccion a la Informatica", 1, 2, 48);
    Asignatura a6 = new Asignatura("Programacion II", 1, 2, 64);
    Asignatura a7 = new Asignatura("Algebra", 1, 2, 48);
    Asignatura a8 = new Asignatura("Fisica I", 1, 2, 48);
    Asignatura a9 = new Asignatura("Programacion III", 2, 1, 64);
    Asignatura a10 = new Asignatura("Base de Datos", 2, 1, 64);
    Asignatura a11 = new Asignatura("Estructuras de Datos", 2, 1, 48);
    Asignatura a12 = new Asignatura("Sistemas Operativos", 2, 2, 48);
    Asignatura a13 = new Asignatura("Ingenieria de Software", 3, 1, 64);
    Asignatura a14 = new Asignatura("Redes de Computadoras", 3, 1, 48);
    Asignatura a15 = new Asignatura("Inteligencia Artificial", 3, 2, 64);


    // PLANES DOCENTES

    FTC.getInstancia().agregarPlanDocente(new PlanDocente(1, p1, a1, g1));
    FTC.getInstancia().agregarPlanDocente(new PlanDocente(1, p2, a2, g1));
    FTC.getInstancia().agregarPlanDocente(new PlanDocente(1, p3, a3, g1));
    FTC.getInstancia().agregarPlanDocente(new PlanDocente(1, p4, a4, g1));

    FTC.getInstancia().agregarPlanDocente(new PlanDocente(2, p5, a5, g2));
    FTC.getInstancia().agregarPlanDocente(new PlanDocente(2, p6, a6, g2));
    FTC.getInstancia().agregarPlanDocente(new PlanDocente(2, p7, a7, g2));
    FTC.getInstancia().agregarPlanDocente(new PlanDocente(2, p8, a8, g2));

    FTC.getInstancia().agregarPlanDocente(new PlanDocente(1, p9, a9, g3));
    FTC.getInstancia().agregarPlanDocente(new PlanDocente(1, p10, a10, g3));
    FTC.getInstancia().agregarPlanDocente(new PlanDocente(1, p1, a11, g3));
    FTC.getInstancia().agregarPlanDocente(new PlanDocente(2, p2, a12, g4));

    FTC.getInstancia().agregarPlanDocente(new PlanDocente(1, p3, a13, g4));
    FTC.getInstancia().agregarPlanDocente(new PlanDocente(1, p4, a14, g4));
    FTC.getInstancia().agregarPlanDocente(new PlanDocente(2, p5, a15, g4));

    FTC.getInstancia().agregarPlanDocente(new PlanDocente(1, p6, a1, g5));
    FTC.getInstancia().agregarPlanDocente(new PlanDocente(1, p7, a2, g5));
    FTC.getInstancia().agregarPlanDocente(new PlanDocente(1, p8, a3, g5));
    FTC.getInstancia().agregarPlanDocente(new PlanDocente(2, p9, a4, g5));
    FTC.getInstancia().agregarPlanDocente(new PlanDocente(2, p10, a5, g5));


    // ABRIR LA INTERFAZ PRINCIPAL

    EventQueue.invokeLater(new Runnable() {
        public void run() {
            try {
                Pantalla_Principal frame = new Pantalla_Principal();
                frame.setLocationRelativeTo(null);
                frame.setVisible(true);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    });

}
}
