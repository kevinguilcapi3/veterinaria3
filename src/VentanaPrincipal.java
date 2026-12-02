import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.GridLayout;
import java.util.ArrayList;
import java.util.Locale;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JMenu;
import javax.swing.JMenuBar;
import javax.swing.JMenuItem;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JSpinner;
import javax.swing.JTabbedPane;
import javax.swing.JTextArea;
import javax.swing.JTextField;
import javax.swing.SpinnerNumberModel;

public class VentanaPrincipal extends JFrame {
    private final Clinica clinica;

    private final JTextArea areaPacientes = new JTextArea();
    private final JTextArea areaTurnos = new JTextArea();
    private final JTextArea areaResumen = new JTextArea();

    private final JTextField campoBusqueda = new JTextField(18);
    private final JTextField campoNombre = new JTextField();
    private final JTextField campoEdad = new JTextField();
    private final JTextField campoPeso = new JTextField();
    private final JTextField campoDueno = new JTextField();
    private final JTextField campoTelefono = new JTextField();

    private final JComboBox<String> selectorEspecie =
            new JComboBox<>(new String[]{"Perro", "Gato", "Conejo"});
    private final JComboBox<Paciente> selectorPaciente = new JComboBox<>();
    private final JComboBox<String> selectorTurno = new JComboBox<>();
    private final JSpinner selectorVacunas = new JSpinner(
            new SpinnerNumberModel(0, 0, 3, 1));

    public VentanaPrincipal(Clinica clinica) {
        super("Clínica Veterinaria San Roque");
        this.clinica = clinica;

        configurarVentana();
        crearMenu();
        agregarContenido();
        actualizarPantalla();
    }

    private void configurarVentana() {
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(850, 600);
        setLocationRelativeTo(null);
    }

    private void crearMenu() {
        JMenuBar barraMenu = new JMenuBar();

        JMenu menuArchivo = new JMenu("Archivo");
        JMenuItem opcionSalir = new JMenuItem("Salir");
        opcionSalir.addActionListener(evento -> dispose());
        menuArchivo.add(opcionSalir);

        JMenu menuAyuda = new JMenu("Ayuda");
        JMenuItem opcionAcercaDe = new JMenuItem("Acerca de");
        opcionAcercaDe.addActionListener(evento -> mostrarMensaje(
                "Sistema de gestión para la Clínica Veterinaria San Roque."));
        menuAyuda.add(opcionAcercaDe);

        barraMenu.add(menuArchivo);
        barraMenu.add(menuAyuda);
        setJMenuBar(barraMenu);
    }

    private void agregarContenido() {
        JLabel titulo = new JLabel(
                "<html><h1>Clínica Veterinaria San Roque</h1>"
                + "<p>Bienvenida. Seleccione una sección para comenzar.</p></html>");

        JTabbedPane pestanas = new JTabbedPane();
        pestanas.addTab("Pacientes", crearPanelPacientes());
        pestanas.addTab("Agenda y cobro", crearPanelAgenda());
        pestanas.addTab("Resumen del día", crearPanelResumen());

        add(titulo, BorderLayout.NORTH);
        add(pestanas, BorderLayout.CENTER);
    }

    private JPanel crearPanelPacientes() {
        JPanel panel = new JPanel(new BorderLayout(8, 8));
        panel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        JPanel busqueda = new JPanel(new FlowLayout(FlowLayout.LEFT));
        JButton botonBuscar = new JButton("Buscar");
        JButton botonMostrarTodos = new JButton("Mostrar todos");
        busqueda.add(new JLabel("Nombre del dueño:"));
        busqueda.add(campoBusqueda);
        busqueda.add(botonBuscar);
        busqueda.add(botonMostrarTodos);

        prepararArea(areaPacientes);
        areaPacientes.setText("Aquí aparecerán los pacientes registrados.");

        JPanel formulario = new JPanel(new GridLayout(0, 2, 6, 6));
        formulario.setBorder(BorderFactory.createTitledBorder("Registrar una mascota"));
        formulario.add(new JLabel("Especie:"));
        formulario.add(selectorEspecie);
        formulario.add(new JLabel("Nombre del animal:"));
        formulario.add(campoNombre);
        formulario.add(new JLabel("Edad en años:"));
        formulario.add(campoEdad);
        formulario.add(new JLabel("Peso en kg:"));
        formulario.add(campoPeso);
        formulario.add(new JLabel("Nombre del dueño:"));
        formulario.add(campoDueno);
        formulario.add(new JLabel("Teléfono:"));
        formulario.add(campoTelefono);

        JButton botonRegistrar = new JButton("Registrar paciente");
        JPanel parteInferior = new JPanel(new BorderLayout(6, 6));
        parteInferior.add(formulario, BorderLayout.CENTER);
        parteInferior.add(botonRegistrar, BorderLayout.SOUTH);

        panel.add(busqueda, BorderLayout.NORTH);
        panel.add(new JScrollPane(areaPacientes), BorderLayout.CENTER);
        panel.add(parteInferior, BorderLayout.SOUTH);

        botonBuscar.addActionListener(evento -> buscarMascotas());
        botonMostrarTodos.addActionListener(evento -> mostrarTodosLosPacientes());
        botonRegistrar.addActionListener(evento -> registrarPaciente());
        return panel;
    }

    private JPanel crearPanelAgenda() {
        JPanel panel = new JPanel(new BorderLayout(8, 8));
        panel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        JLabel instrucciones = new JLabel(
                "Elija una mascota, un turno disponible y cuántas vacunas aplicar.");
        JPanel formulario = new JPanel(new GridLayout(0, 2, 8, 8));
        formulario.setBorder(BorderFactory.createTitledBorder("Nueva atención"));
        formulario.add(new JLabel("Paciente:"));
        formulario.add(selectorPaciente);
        formulario.add(new JLabel("Turno:"));
        formulario.add(selectorTurno);
        formulario.add(new JLabel("Vacunas (0 a 3):"));
        formulario.add(selectorVacunas);

        JButton botonAtender = new JButton("Asignar turno, atender y cobrar");
        JPanel parteSuperior = new JPanel(new BorderLayout(6, 6));
        parteSuperior.add(instrucciones, BorderLayout.NORTH);
        parteSuperior.add(formulario, BorderLayout.CENTER);
        parteSuperior.add(botonAtender, BorderLayout.SOUTH);

        prepararArea(areaTurnos);
        panel.add(parteSuperior, BorderLayout.NORTH);
        panel.add(new JScrollPane(areaTurnos), BorderLayout.CENTER);

        botonAtender.addActionListener(evento -> atenderYCobrar());
        return panel;
    }

    private JPanel crearPanelResumen() {
        JPanel panel = new JPanel(new BorderLayout(8, 8));
        panel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        prepararArea(areaResumen);
        JButton botonActualizar = new JButton("Actualizar resumen");
        panel.add(new JScrollPane(areaResumen), BorderLayout.CENTER);
        panel.add(botonActualizar, BorderLayout.SOUTH);

        botonActualizar.addActionListener(evento -> mostrarResumen());
        return panel;
    }

    private void prepararArea(JTextArea area) {
        area.setEditable(false);
        area.setFont(new java.awt.Font("Monospaced", java.awt.Font.PLAIN, 14));
        area.setBorder(BorderFactory.createEmptyBorder(8, 8, 8, 8));
    }

    private void buscarMascotas() {
        String nombreDueno = campoBusqueda.getText().trim();
        if (nombreDueno.isEmpty()) {
            mostrarAviso("Escriba el nombre del dueño que desea buscar.");
            return;
        }

        ArrayList<Paciente> encontrados = clinica.buscarPorDueno(nombreDueno);
        mostrarListaPacientes(encontrados);

        if (encontrados.isEmpty()) {
            mostrarAviso("No encontramos mascotas con ese nombre de dueño.");
        }
    }

    private void mostrarTodosLosPacientes() {
        mostrarListaPacientes(clinica.getPacientes());
    }

    private void mostrarListaPacientes(ArrayList<Paciente> pacientes) {
        areaPacientes.setText("");
        if (pacientes.isEmpty()) {
            areaPacientes.setText("No hay pacientes para mostrar.");
            return;
        }

        areaPacientes.append("PACIENTES REGISTRADOS\n");
        areaPacientes.append("------------------------------------------------------------\n");
        for (Paciente paciente : pacientes) {
            areaPacientes.append("Ficha: " + paciente.getNumeroFicha());
            areaPacientes.append(" | Mascota: " + paciente.getNombre());
            areaPacientes.append(" | Especie: " + paciente.getEspecie());
            areaPacientes.append(" | Edad: " + paciente.getEdad() + " años");
            areaPacientes.append(" | Peso: ");
            areaPacientes.append(String.format(Locale.US, "%.1f kg", paciente.getPeso()));
            areaPacientes.append("\nDueño: " + paciente.getDueno());
            areaPacientes.append(" | Teléfono: " + paciente.getTelefono() + "\n\n");
        }
    }

    private void registrarPaciente() {
        try {
            int edad = Integer.parseInt(campoEdad.getText().trim());
            double peso = Double.parseDouble(
                    campoPeso.getText().trim().replace(',', '.'));

            Paciente paciente = clinica.registrarPaciente(
                    (String) selectorEspecie.getSelectedItem(),
                    campoNombre.getText(),
                    edad,
                    peso,
                    campoDueno.getText(),
                    campoTelefono.getText());

            limpiarFormulario();
            actualizarPantalla();
            mostrarMensaje("¡Paciente registrado! Su número de ficha es "
                    + paciente.getNumeroFicha() + ".");
        } catch (NumberFormatException e) {
            mostrarAviso("Revise la edad y el peso. Use números válidos.");
        } catch (IllegalArgumentException e) {
            mostrarAviso(e.getMessage());
        }
    }

    private void limpiarFormulario() {
        campoNombre.setText("");
        campoEdad.setText("");
        campoPeso.setText("");
        campoDueno.setText("");
        campoTelefono.setText("");
        selectorEspecie.setSelectedIndex(0);
    }

    private void atenderYCobrar() {
        Paciente paciente = (Paciente) selectorPaciente.getSelectedItem();
        String turnoElegido = (String) selectorTurno.getSelectedItem();

        if (paciente == null) {
            mostrarAviso("Primero registre una mascota.");
            return;
        }
        if (turnoElegido == null) {
            mostrarAviso("Ya no quedan turnos disponibles.");
            return;
        }

        int numeroTurno = obtenerNumeroTurno(turnoElegido);
        int cantidadVacunas = (Integer) selectorVacunas.getValue();

        try {
            Atencion atencion = clinica.atenderPaciente(
                    paciente.getNumeroFicha(), numeroTurno, cantidadVacunas);
            mostrarRecibo(atencion);
            selectorVacunas.setValue(0);
            actualizarPantalla();
        } catch (IllegalArgumentException | IllegalStateException e) {
            mostrarAviso(e.getMessage());
        }
    }

    private int obtenerNumeroTurno(String turnoElegido) {
        int separador = turnoElegido.indexOf(" - ");
        return Integer.parseInt(turnoElegido.substring(0, separador));
    }

    private void mostrarRecibo(Atencion atencion) {
        Paciente paciente = atencion.getPaciente();
        String recibo = String.format(Locale.US,
                "¡Atención registrada!%n%n"
                + "Mascota: %s (ficha %d)%n"
                + "Turno: %s%n"
                + "Consulta: $%.2f%n"
                + "Vacunas (%d): $%.2f%n"
                + "TOTAL: $%.2f",
                paciente.getNombre(), paciente.getNumeroFicha(),
                atencion.getHorario(), atencion.getValorConsulta(),
                atencion.getCantidadVacunas(), atencion.getValorVacunas(),
                atencion.getTotal());

        if (paciente.getEdad() > 10) {
            recibo += "\n\nSe aplicó el descuento de adulto mayor en la consulta.";
        }

        mostrarMensaje(recibo);
    }

    private void actualizarPantalla() {
        mostrarTodosLosPacientes();
        actualizarListaDePacientes();
        actualizarListaDeTurnos();
        mostrarResumen();
    }

    private void actualizarListaDePacientes() {
        selectorPaciente.removeAllItems();
        for (Paciente paciente : clinica.getPacientes()) {
            selectorPaciente.addItem(paciente);
        }
    }

    private void actualizarListaDeTurnos() {
        selectorTurno.removeAllItems();
        for (Integer numeroTurno : clinica.getTurnosDisponibles()) {
            String opcion = numeroTurno + " - "
                    + clinica.getHorarioTurno(numeroTurno);
            selectorTurno.addItem(opcion);
        }

        areaTurnos.setText("AGENDA DEL DÍA\n\n");
        for (int numeroTurno = 1; numeroTurno <= 8; numeroTurno++) {
            areaTurnos.append(clinica.getHorarioTurno(numeroTurno) + "  -  ");
            if (clinica.estaDisponible(numeroTurno)) {
                areaTurnos.append("Disponible\n");
            } else {
                Atencion atencion = clinica.getAtencion(numeroTurno);
                areaTurnos.append("Ocupado - "
                        + atencion.getPaciente().getNombre() + "\n");
            }
        }
    }

    private void mostrarResumen() {
        areaResumen.setText("RESUMEN DEL DÍA\n\n");
        areaResumen.append(String.format(Locale.US,
                "Total recaudado:       $%.2f%n",
                clinica.getTotalRecaudado()));
        areaResumen.append("Atenciones realizadas: "
                + clinica.getCantidadAtenciones() + "\n\n");
        areaResumen.append("Perros atendidos:       "
                + clinica.contarAtenciones("Perro") + "\n");
        areaResumen.append("Gatos atendidos:        "
                + clinica.contarAtenciones("Gato") + "\n");
        areaResumen.append("Conejos atendidos:      "
                + clinica.contarAtenciones("Conejo") + "\n\n");
        areaResumen.append("Vacunas aplicadas:      "
                + clinica.getTotalVacunas());
    }

    private void mostrarAviso(String mensaje) {
        JOptionPane.showMessageDialog(
                this, mensaje, "Revisa los datos", JOptionPane.WARNING_MESSAGE);
    }

    private void mostrarMensaje(String mensaje) {
        JOptionPane.showMessageDialog(
                this, mensaje, "Clínica San Roque", JOptionPane.INFORMATION_MESSAGE);
    }
}
