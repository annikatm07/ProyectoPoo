package controladora;

import java.util.ArrayList;

import logica.entidades.Estudiante;
import logica.entidades.FTC;

public class ControladoraReporte3 {
	public ArrayList<ArrayList <Estudiante>> obtenerEstXcantArrastres(){
	ArrayList<ArrayList<Estudiante>> estudiantes = FTC.getInstancia().agruparEstXcantArrastres();
	return estudiantes;
	}
}
