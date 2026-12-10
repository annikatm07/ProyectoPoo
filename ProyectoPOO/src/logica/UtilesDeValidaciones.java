package logica;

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
		if(str != null && !str.trim().isEmpty()){
			valido=true;	
		}
		return valido;
	}


    public boolean validarLetras(String str) {
        boolean valido = false;

        if (str != null && str.matches("[\\p{L} ]+")) {
            valido = true;
        }

        return valido;
    }
    
    public boolean validarCi(String ci) {

        boolean valido = true;

        if (ci == null || ci.length() != 11) {

            valido = false;

        } else {

            for (int i = 0; i < ci.length(); i++) {

                char c = ci.charAt(i);

                if (c < '0' || c > '9') {
                    valido = false;
                }
            }
        }

        return valido;
    }
 // VALIDAR QUE SEA UN NÚMERO ENTERO

    public boolean validarNumeros(String texto) {

        boolean valido = true;

        if (texto == null || texto.isEmpty()) {
            valido = false;
        } else {
            for (int i = 0; i < texto.length(); i++) {
                if (Character.isDigit(texto.charAt(i)) == false) {
                    valido = false;
                }
            }
        }

        return valido;
    }
}
