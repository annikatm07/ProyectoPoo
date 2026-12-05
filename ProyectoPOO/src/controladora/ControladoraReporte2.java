package controladora;

import logica.entidades.FTC;
import logica.entidades.Grupo;


public class ControladoraReporte2 {
	public Grupo BuscarGrupo(String nombreGrupo){  //Interfaz manda un nombre y se revisa ese grupo
		Grupo grupo = null;
		for (int i=0; i< FTC.getInstancia().getGrupos().size();i++){
			Grupo g=FTC.getInstancia().getGrupos().get(i);
			if(g.getNombre().equalsIgnoreCase(nombreGrupo)){
				grupo= g;
				break;
			}
		}
		return grupo; 

	}


	public Object[][] generarReporte(String nombreGrupo) {
		Object[][] tabla= null;
		Grupo grupo = BuscarGrupo(nombreGrupo);
		if (grupo != null) {
			tabla=FTC.getInstancia().NotasFinalesPorGrupo(grupo);
		}
		return tabla;
	}

}
