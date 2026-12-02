public class Conejo extends Paciente {
    public Conejo(String nombre, int edad, double peso, String dueno, String telefono) {
        super(nombre, edad, peso, dueno, telefono);
    }

    @Override
    public String getEspecie() {
        return "Conejo";
    }

    @Override
    protected double getTarifaBaseConsulta() {
        return 18.0;
    }
}
