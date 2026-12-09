package logica;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter; 
import java.time.format.DateTimeParseException;
import java.time.format.ResolverStyle;
import java.util.ArrayList;





import logica.entidades.*;

public class UtilesDeValidaciones {
	static private UtilesDeValidaciones instancia = null;

	public static UtilesDeValidaciones getInstancia() {
		if (instancia == null) {
			instancia = new UtilesDeValidaciones();
			System.out.println("Se creo una instancia.");
		}

		return instancia;
	}
	
	public boolean validarEspacio(String str){
		boolean valido=false;
		if(str != null && (!str.isEmpty() || !str.trim().isEmpty())){
			valido=true;	
		}
		return valido;
	}

public boolean validarLetras(String str){
	boolean valido=false;
	if(str.matches("[a-zA-ZÃ¡Ã©Ã­Ã³ÃºÃ�Ã‰Ã�Ã“ÃšÃ±Ã‘ ]+")){
		valido=true;
	}
	
	
	return valido;
}

public boolean validarNuevo(String str, ArrayList<? extends Persona> arr){
	boolean valido=true;
	for(int i=0; i<arr.size(); i++){
		if(arr.get(i).getNombre().equalsIgnoreCase(str)){
			valido=false;
			break;
		}
	}
	return valido;
}

public boolean validarCarnet(String ci){
	boolean valido = true;
	for(int i = 0;i < ci.length();i++){
		char c = ci.charAt(i);
		if(c < '0' || c > '9'){
			valido = false;
		}
	}
	return valido;
}
}
