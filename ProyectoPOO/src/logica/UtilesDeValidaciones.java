package logica;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter; 
import java.time.format.DateTimeParseException;
import java.time.format.ResolverStyle;
import java.util.ArrayList;




import logica.entidades.*;

public class UtilesDeValidaciones {
	static private UtilesDeValidaciones instancia = null;
	public String validarCI(String ci){


		//11 digitos,todos num,fecha nacimiento primeros 6 num, 7 siglo de nacimiento sigloxx=0-5, xxi=6-8,todos positivos,10 sexo par masc impar fem 0 es par

		if(ci == null){
			throw new IllegalArgumentException("ERROR : El carnet de identidad no puede ser nulo.");
		}if(ci.length() != 11){
			throw new IllegalArgumentException("ERROR : El carnet debe contener 11 caracteres.");
		}for(int i = 0;i<ci.length();i++){
			char c = ci.charAt(i);
			if(c < '0' || c > '9'){
				throw new IllegalArgumentException("ERROR : Caracter inv√°lido en posici√≥n" + i + ":" + c + ".Solo se permiten d√≠gitos del 0-9.");
			}
		}try{
			DateTimeFormatter formatter = DateTimeFormatter.ofPattern(ci).withResolverStyle(ResolverStyle.STRICT);
			LocalDate.parse(ci,formatter);
		}catch(DateTimeParseException e){

		}

		return ci;
	}


	public static UtilesDeValidaciones getInstancia() {
		if (instancia == null) {
			instancia = new UtilesDeValidaciones();
			System.out.println("Se creo una instancia.");
		}

		return instancia;
	}
	public boolean validarEspacio(String str){
		boolean valido=false;
		if(!str.isEmpty() || !str.trim().isEmpty()){
			valido=true;	
		}
		return valido;
	}

public boolean validarLetras(String str){
	boolean valido=false;
	if(str.matches("[a-zA-Z·ÈÌÛ˙¡…Õ”⁄Ò— ]+")){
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


}
