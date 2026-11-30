package logica;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter; 
import java.time.format.DateTimeParseException;
import java.time.format.ResolverStyle;
import java.util.ArrayList;

import logica.entidades.FTC;
import logica.entidades.PlanDocente;
import logica.entidades.Profesor;

public class UtilesDeValidaciones {
	public String validarCI(String ci){
		
		
		//11 digitos,todos num,fecha nacimiento primeros 6 num, 7 siglo de nacimiento sigloxx=0-5, xxi=6-8,todos positivos,10 sexo par masc impar fem 0 es par
		
		if(ci == null){
			throw new IllegalArgumentException("ERROR : El carnet de identidad no puede ser nulo.");
		}if(ci.length() != 11){
			throw new IllegalArgumentException("ERROR : El carnet debe contener 11 caracteres.");
		}for(int i = 0;i<ci.length();i++){
			char c = ci.charAt(i);
			if(c < '0' || c > '9'){
				throw new IllegalArgumentException("ERROR : Caracter inválido en posición" + i + ":" + c + ".Solo se permiten dígitos del 0-9.");
			}
		}try{
			DateTimeFormatter formatter = DateTimeFormatter.ofPattern(ci).withResolverStyle(ResolverStyle.STRICT);
			LocalDate.parse(ci,formatter);
		}catch(DateTimeParseException e){
			
		}
		
		return ci;
	}
	
	

}

//Reportes



public ArrayList<PlanDocente> PlanDocentePorProfesor (Profesor profesor, FTC ftc) {
ArrayList<PlanDocente>pD= new ArrayList<PlanDocente>();
for(int i=0; i<ftc.getPlanesDocentes().size(); i++){
	if(ftc.getPlanesDocentes().get(i).getProfesor()==profesor){
		pD.add(ftc.getPlanesDocentes().get(i));	
	}
}

return pD;
}
}


