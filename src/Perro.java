public class Perro extends Paciente {
    public Perro(String nombre, int edad, double peso, String dueno, String telefono) {
        super(nombre, edad, peso, dueno, telefono);
    }

    @Override
    public String getEspecie() {
        return "Perro";
    }

    @Override
    protected double getTarifaBaseConsulta() {
        return 25.0;
    }

    @Override
    public double calcularValorConsulta() {
        double tarifa = super.calcularValorConsulta();
        if (getPeso() > 25) {
            tarifa += 5.0;
        }
        return tarifa;
    }
}
