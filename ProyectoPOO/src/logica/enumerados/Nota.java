package logica.enumerados;
public enum Nota {

    DOS("2"),
    TRES("3"),
    CUATRO("4"),
    CINCO("5"),
    NE("-");

    private String valor;

    private Nota(String valor) {
        this.valor = valor;
    }

    @Override
    public String toString() {
        return valor;
    }
}