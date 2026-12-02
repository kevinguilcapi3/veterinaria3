import javax.swing.SwingUtilities;

public class Main {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            Clinica clinica = new Clinica();
            cargarPacientesDePrueba(clinica);
            new VentanaPrincipal(clinica).setVisible(true);
        });
    }

    private static void cargarPacientesDePrueba(Clinica clinica) {
        clinica.registrarPaciente(new Perro("Firulais", 12, 30.0, "Andres Mora", "0991234567"));
        clinica.registrarPaciente(new Gato("Misha", 3, 4.5, "Carla Vega", "0987654321"));
        clinica.registrarPaciente(new Conejo("Tambor", 2, 1.8, "Carla Vega", "0987654321"));
        clinica.registrarPaciente(new Perro("Rocky", 4, 12.0, "Pedro Ruiz", "0975551234"));
    }
}
