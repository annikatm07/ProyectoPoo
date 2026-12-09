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

    public boolean validarEspacio(String str) {
        boolean valido = false;

        if (str != null && !str.trim().isEmpty()) {
            valido = true;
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
        return valido;
    }

    public boolean validarLetras(String str) {
        boolean valido = false;

        if (str != null && str.matches("[\\p{L} ]+")) {
            valido = true;
        }

        return valido;
    }
}
