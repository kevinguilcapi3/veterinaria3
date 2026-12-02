public class Gato extends Paciente {
    public Gato(String nombre, int edad, double peso, String dueno, String telefono) {
        super(nombre, edad, peso, dueno, telefono);
    }

    @Override
    public String getEspecie() {
        return "Gato";
    }

    @Override
    protected double getTarifaBaseConsulta() {
        return 20.0;
    }
}
