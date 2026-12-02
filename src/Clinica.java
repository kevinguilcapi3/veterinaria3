import java.util.ArrayList;
import java.util.Locale;

public class Clinica {
    private static final String[] HORARIOS = {
        "09:00", "10:00", "11:00", "12:00",
        "13:00", "14:00", "15:00", "16:00"
    };

    private final ArrayList<Paciente> pacientes = new ArrayList<>();
    private final Atencion[] atenciones = new Atencion[HORARIOS.length];

    public Paciente registrarPaciente(Paciente paciente) {
        if (paciente == null) {
            throw new IllegalArgumentException("El paciente no puede ser nulo.");
        }
        paciente.asignarNumeroFicha(pacientes.size() + 1);
        pacientes.add(paciente);
        return paciente;
    }

    public Paciente registrarPaciente(
            String especie, String nombre, int edad, double peso, String dueno, String telefono) {
        if (especie == null) {
            throw new IllegalArgumentException("La especie no puede estar vacia.");
        }

        Paciente paciente;
        switch (especie.trim().toLowerCase(Locale.ROOT)) {
            case "perro":
                paciente = new Perro(nombre, edad, peso, dueno, telefono);
                break;
            case "gato":
                paciente = new Gato(nombre, edad, peso, dueno, telefono);
                break;
            case "conejo":
                paciente = new Conejo(nombre, edad, peso, dueno, telefono);
                break;
            default:
                throw new IllegalArgumentException("Solo se registran perros, gatos y conejos.");
        }
        return registrarPaciente(paciente);
    }

    public Paciente buscarPaciente(int numeroFicha) {
        for (Paciente paciente : pacientes) {
            if (paciente.getNumeroFicha() == numeroFicha) {
                return paciente;
            }
        }
        return null;
    }

    public ArrayList<Paciente> buscarPorDueno(String nombreDueno) {
        ArrayList<Paciente> encontrados = new ArrayList<>();
        if (nombreDueno == null) {
            return encontrados;
        }

        String busqueda = nombreDueno.trim();
        for (Paciente paciente : pacientes) {
            if (paciente.getDueno().equalsIgnoreCase(busqueda)) {
                encontrados.add(paciente);
            }
        }
        return encontrados;
    }

    public ArrayList<Paciente> getPacientes() {
        return new ArrayList<>(pacientes);
    }

    public ArrayList<Integer> getTurnosDisponibles() {
        ArrayList<Integer> disponibles = new ArrayList<>();
        for (int i = 0; i < atenciones.length; i++) {
            if (atenciones[i] == null) {
                disponibles.add(i + 1);
            }
        }
        return disponibles;
    }

    public String getHorarioTurno(int numeroTurno) {
        validarNumeroTurno(numeroTurno);
        return HORARIOS[numeroTurno - 1];
    }

    public boolean estaDisponible(int numeroTurno) {
        validarNumeroTurno(numeroTurno);
        return atenciones[numeroTurno - 1] == null;
    }

    public Atencion getAtencion(int numeroTurno) {
        validarNumeroTurno(numeroTurno);
        return atenciones[numeroTurno - 1];
    }

    public Atencion atenderPaciente(int numeroFicha, int numeroTurno, int cantidadVacunas) {
        validarNumeroTurno(numeroTurno);
        if (cantidadVacunas < 0 || cantidadVacunas > 3) {
            throw new IllegalArgumentException("La cantidad de vacunas debe estar entre 0 y 3.");
        }
        if (!estaDisponible(numeroTurno)) {
            throw new IllegalStateException("El turno ya esta ocupado.");
        }

        Paciente paciente = buscarPaciente(numeroFicha);
        if (paciente == null) {
            throw new IllegalArgumentException("No existe un paciente con esa ficha.");
        }

        Atencion atencion = new Atencion(paciente, getHorarioTurno(numeroTurno), cantidadVacunas);
        atenciones[numeroTurno - 1] = atencion;
        return atencion;
    }

    private void validarNumeroTurno(int numeroTurno) {
        if (numeroTurno < 1 || numeroTurno > HORARIOS.length) {
            throw new IllegalArgumentException("El turno debe estar entre 1 y " + HORARIOS.length + ".");
        }
    }

    public int getCantidadAtenciones() {
        int cantidad = 0;
        for (Atencion atencion : atenciones) {
            if (atencion != null) {
                cantidad++;
            }
        }
        return cantidad;
    }

    public int contarAtenciones(String especie) {
        int cantidad = 0;
        for (Atencion atencion : atenciones) {
            if (atencion != null && atencion.getPaciente().getEspecie().equalsIgnoreCase(especie)) {
                cantidad++;
            }
        }
        return cantidad;
    }

    public int getTotalVacunas() {
        int cantidad = 0;
        for (Atencion atencion : atenciones) {
            if (atencion != null) {
                cantidad += atencion.getCantidadVacunas();
            }
        }
        return cantidad;
    }

    public double getTotalRecaudado() {
        double total = 0;
        for (Atencion atencion : atenciones) {
            if (atencion != null) {
                total += atencion.getTotal();
            }
        }
        return Math.round(total * 100.0) / 100.0;
    }
}
