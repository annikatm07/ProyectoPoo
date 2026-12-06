package controladora;

import logica.entidades.*;
import logica.enumerados.*;
import logica.UtilesDeValidaciones;

public class ControladoraAgregar {


	public void crearProfesor(String nombre, String ci, String direccion,
            String centroLaboral, String organismoCentro, float salario,
            CategoriaDocente categoriaDocente, CargoConsejo cargoConsejo,
            CategoriaCientifica categoriaCientifica) {

        FTC.getInstancia().crearProfesor(nombre, ci, direccion,
                centroLaboral, organismoCentro, salario, categoriaDocente,
                cargoConsejo, categoriaCientifica);
    }
	
	public boolean comprobarNuevo(String str){//no terminado
		boolean valido=false;
		valido=UtilesDeValidaciones.
		
		
		return valido;
	}
	
}

