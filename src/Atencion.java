public class Atencion {
    private static final double PRECIO_VACUNA = 12.0;

    private final Paciente paciente;
    private final String horario;
    private final int cantidadVacunas;
    private final double valorConsulta;
    private final double valorVacunas;
    private final double total;

    public Atencion(Paciente paciente, String horario, int cantidadVacunas) {
        if (paciente == null) {
            throw new IllegalArgumentException("Debe indicar un paciente.");
        }
        if (cantidadVacunas < 0 || cantidadVacunas > 3) {
            throw new IllegalArgumentException("La cantidad de vacunas debe estar entre 0 y 3.");
        }

        this.paciente = paciente;
        this.horario = horario;
        this.cantidadVacunas = cantidadVacunas;

        double consulta = paciente.calcularValorConsulta();
        if (paciente.getEdad() > 10) {
            consulta *= 0.85;
        }
        this.valorConsulta = redondear(consulta);
        this.valorVacunas = redondear(cantidadVacunas * PRECIO_VACUNA);
        this.total = redondear(valorConsulta + valorVacunas);
    }

    private double redondear(double valor) {
        return Math.round(valor * 100.0) / 100.0;
    }

    public Paciente getPaciente() {
        return paciente;
    }

    public String getHorario() {
        return horario;
    }

    public int getCantidadVacunas() {
        return cantidadVacunas;
    }

    public double getValorConsulta() {
        return valorConsulta;
    }

    public double getValorVacunas() {
        return valorVacunas;
    }

    public double getTotal() {
        return total;
    }
}
