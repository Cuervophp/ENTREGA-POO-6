
package EJERCICIO_CRUD;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.io.IOException;
import java.util.List;

public class VentanaPrincipal extends JFrame {

    private GestorContactos gestor;

    private JTextField txtNombre;
    private JTextField txtApellido;
    private JTextField txtTelefono;
    private JTextField txtCorreo;

    private JTable tabla;
    private DefaultTableModel modelo;

    private String telefonoSeleccionado;

    public VentanaPrincipal() {

        gestor = new GestorContactos();
        telefonoSeleccionado = null;

        configurarVentana();
        cargarContactos();
    }

    private void configurarVentana() {

        setTitle("Sistema de Gestion de Contactos");
        setSize(850, 600);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setResizable(false);

        JLabel titulo = new JLabel(
            "GESTION DE CONTACTOS",
            SwingConstants.CENTER
        );

        titulo.setFont(new Font("Arial", Font.BOLD, 24));

        JPanel panelSuperior = new JPanel(new BorderLayout());
        panelSuperior.setBorder(
            BorderFactory.createEmptyBorder(20, 10, 15, 10)
        );
        panelSuperior.add(titulo, BorderLayout.CENTER);

        add(panelSuperior, BorderLayout.NORTH);

        JPanel panelFormulario = new JPanel(
            new GridLayout(4, 2, 10, 12)
        );

        panelFormulario.setBorder(
            BorderFactory.createTitledBorder("Datos del contacto")
        );

        txtNombre = new JTextField();
        txtApellido = new JTextField();
        txtTelefono = new JTextField();
        txtCorreo = new JTextField();

        panelFormulario.add(new JLabel("Nombre:"));
        panelFormulario.add(txtNombre);

        panelFormulario.add(new JLabel("Apellido:"));
        panelFormulario.add(txtApellido);

        panelFormulario.add(new JLabel("Telefono:"));
        panelFormulario.add(txtTelefono);

        panelFormulario.add(new JLabel("Correo electronico:"));
        panelFormulario.add(txtCorreo);

        String[] columnas = {
            "Nombre", "Apellido", "Telefono", "Correo"
        };

        modelo = new DefaultTableModel(columnas, 0) {

            @Override
            public boolean isCellEditable(int fila, int columna) {
                return false;
            }
        };

        tabla = new JTable(modelo);
        tabla.setRowHeight(25);
        tabla.setSelectionMode(
            ListSelectionModel.SINGLE_SELECTION
        );

        JScrollPane desplazamiento = new JScrollPane(tabla);

        JPanel panelCentro = new JPanel(new BorderLayout(10, 15));
        panelCentro.setBorder(
            BorderFactory.createEmptyBorder(10, 20, 10, 20)
        );

        panelCentro.add(panelFormulario, BorderLayout.NORTH);
        panelCentro.add(desplazamiento, BorderLayout.CENTER);

        add(panelCentro, BorderLayout.CENTER);

        JButton btnCreate = new JButton("Create");
        JButton btnRead = new JButton("Read");
        JButton btnUpdate = new JButton("Update");
        JButton btnDelete = new JButton("Delete");
        JButton btnLimpiar = new JButton("Limpiar");

        btnCreate.addActionListener(e -> crearContacto());
        btnRead.addActionListener(e -> cargarContactos());
        btnUpdate.addActionListener(e -> actualizarContacto());
        btnDelete.addActionListener(e -> eliminarContacto());
        btnLimpiar.addActionListener(e -> limpiarFormulario());

        JPanel panelBotones = new JPanel(
            new FlowLayout(FlowLayout.CENTER, 12, 15)
        );

        panelBotones.add(btnCreate);
        panelBotones.add(btnRead);
        panelBotones.add(btnUpdate);
        panelBotones.add(btnDelete);
        panelBotones.add(btnLimpiar);

        add(panelBotones, BorderLayout.SOUTH);

        tabla.getSelectionModel().addListSelectionListener(e -> {

            if (!e.getValueIsAdjusting()
                    && tabla.getSelectedRow() != -1) {

                int fila = tabla.getSelectedRow();

                txtNombre.setText(
                    modelo.getValueAt(fila, 0).toString()
                );

                txtApellido.setText(
                    modelo.getValueAt(fila, 1).toString()
                );

                txtTelefono.setText(
                    modelo.getValueAt(fila, 2).toString()
                );

                txtCorreo.setText(
                    modelo.getValueAt(fila, 3).toString()
                );

                telefonoSeleccionado =
                    modelo.getValueAt(fila, 2).toString();
            }
        });
    }

    private void crearContacto() {

        try {
            Contacto contacto = obtenerDatosFormulario();

            gestor.crearContacto(contacto);

            JOptionPane.showMessageDialog(
                this,
                "Contacto registrado correctamente.",
                "Operacion exitosa",
                JOptionPane.INFORMATION_MESSAGE
            );

            limpiarFormulario();
            cargarContactos();

        } catch (IllegalArgumentException ex) {
            mostrarError(ex.getMessage());

        } catch (IOException ex) {
            mostrarError("Error al guardar el contacto: "
                    + ex.getMessage());
        }
    }

    private void cargarContactos() {

        try {
            List<Contacto> contactos = gestor.leerContactos();

            modelo.setRowCount(0);

            for (Contacto contacto : contactos) {

                Object[] fila = {
                    contacto.getNombre(),
                    contacto.getApellido(),
                    contacto.getTelefono(),
                    contacto.getCorreo()
                };

                modelo.addRow(fila);
            }

        } catch (IOException ex) {
            mostrarError("Error al leer los contactos: "
                    + ex.getMessage());
        }
    }

    private void actualizarContacto() {

        if (telefonoSeleccionado == null) {
            mostrarError(
                "Seleccione un contacto de la tabla para actualizarlo."
            );
            return;
        }

        try {
            Contacto actualizado = obtenerDatosFormulario();

            for (Contacto contacto : gestor.leerContactos()) {

                if (contacto.getTelefono().equals(
                        actualizado.getTelefono())
                        && !contacto.getTelefono().equals(
                            telefonoSeleccionado)) {

                    throw new IllegalArgumentException(
                        "Ya existe otro contacto con ese telefono."
                    );
                }
            }

            boolean resultado = gestor.actualizarContacto(
                telefonoSeleccionado,
                actualizado
            );

            if (resultado) {

                JOptionPane.showMessageDialog(
                    this,
                    "Contacto actualizado correctamente.",
                    "Operacion exitosa",
                    JOptionPane.INFORMATION_MESSAGE
                );

                limpiarFormulario();
                cargarContactos();

            } else {
                mostrarError("No se encontro el contacto.");
            }

        } catch (IllegalArgumentException ex) {
            mostrarError(ex.getMessage());

        } catch (IOException ex) {
            mostrarError("Error al actualizar: "
                    + ex.getMessage());
        }
    }

    private void eliminarContacto() {

        if (telefonoSeleccionado == null) {
            mostrarError(
                "Seleccione un contacto de la tabla para eliminarlo."
            );
            return;
        }

        int respuesta = JOptionPane.showConfirmDialog(
            this,
            "¿Esta seguro de eliminar este contacto?",
            "Confirmar eliminacion",
            JOptionPane.YES_NO_OPTION
        );

        if (respuesta != JOptionPane.YES_OPTION) {
            return;
        }

        try {
            boolean resultado = gestor.eliminarContacto(
                telefonoSeleccionado
            );

            if (resultado) {

                JOptionPane.showMessageDialog(
                    this,
                    "Contacto eliminado correctamente.",
                    "Operacion exitosa",
                    JOptionPane.INFORMATION_MESSAGE
                );

                limpiarFormulario();
                cargarContactos();

            } else {
                mostrarError("No se encontro el contacto.");
            }

        } catch (IOException ex) {
            mostrarError("Error al eliminar: "
                    + ex.getMessage());
        }
    }

    private Contacto obtenerDatosFormulario() {

        String nombre = txtNombre.getText().trim();
        String apellido = txtApellido.getText().trim();
        String telefono = txtTelefono.getText().trim();
        String correo = txtCorreo.getText().trim();

        if (nombre.isEmpty() || apellido.isEmpty()
                || telefono.isEmpty() || correo.isEmpty()) {

            throw new IllegalArgumentException(
                "Todos los campos son obligatorios."
            );
        }

        if (nombre.contains(";") || apellido.contains(";")
                || telefono.contains(";") || correo.contains(";")) {

            throw new IllegalArgumentException(
                "No se permite utilizar punto y coma."
            );
        }

        if (!telefono.matches("[0-9]+")) {
            throw new IllegalArgumentException(
                "El telefono solo debe contener numeros."
            );
        }

        if (!correo.matches("^[^\\s@;]+@[^\\s@;]+\\.[^\\s@;]+$")) {
            throw new IllegalArgumentException(
                "Ingrese un correo electronico valido."
            );
        }

        return new Contacto(
            nombre,
            apellido,
            telefono,
            correo
        );
    }

    private void limpiarFormulario() {

        txtNombre.setText("");
        txtApellido.setText("");
        txtTelefono.setText("");
        txtCorreo.setText("");

        telefonoSeleccionado = null;
        tabla.clearSelection();
    }

    private void mostrarError(String mensaje) {

        JOptionPane.showMessageDialog(
            this,
            mensaje,
            "Error",
            JOptionPane.ERROR_MESSAGE
        );
    }
}
