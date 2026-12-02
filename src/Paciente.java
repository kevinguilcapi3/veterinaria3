public abstract class Paciente {
    private int numeroFicha;
    private final String nombre;
    private final int edad;
    private final double peso;
    private final String dueno;
    private final String telefono;

    protected Paciente(String nombre, int edad, double peso, String dueno, String telefono) {
        this.nombre = validarTexto(nombre, "El nombre del animal");
        this.dueno = validarTexto(dueno, "El nombre del dueno");
        this.telefono = validarTexto(telefono, "El telefono");
        if (edad < 0) {
            throw new IllegalArgumentException("La edad no puede ser negativa.");
        }
        if (peso <= 0 || Double.isInfinite(peso) || Double.isNaN(peso)) {
            throw new IllegalArgumentException("El peso debe ser mayor que cero.");
        }
        this.edad = edad;
        this.peso = peso;
    }

    private String validarTexto(String valor, String campo) {
        if (valor == null || valor.trim().isEmpty()) {
            throw new IllegalArgumentException(campo + " no puede estar vacio.");
        }
        return valor.trim();
    }

    void asignarNumeroFicha(int numeroFicha) {
        if (this.numeroFicha != 0) {
            throw new IllegalStateException("El paciente ya tiene numero de ficha.");
        }
        this.numeroFicha = numeroFicha;
    }

    public int getNumeroFicha() {
        return numeroFicha;
    }

    public String getNombre() {
        return nombre;
    }

    public int getEdad() {
        return edad;
    }

    public double getPeso() {
        return peso;
    }

    public String getDueno() {
        return dueno;
    }

    public String getTelefono() {
        return telefono;
    }

    public abstract String getEspecie();

    protected abstract double getTarifaBaseConsulta();

    public double calcularValorConsulta() {
        return getTarifaBaseConsulta();
    }

    @Override
    public String toString() {
        return "Ficha " + numeroFicha + " - " + nombre + " (" + getEspecie() + ")";
    }
}
