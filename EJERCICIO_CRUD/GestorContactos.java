
package EJERCICIO_CRUD;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;
import java.util.ArrayList;
import java.util.List;

public class GestorContactos {

    private static final Path ARCHIVO = Path.of("contactos.txt");

    public List<Contacto> leerContactos() throws IOException {

        List<Contacto> contactos = new ArrayList<>();

        if (!Files.exists(ARCHIVO)) {
            return contactos;
        }

        try (BufferedReader lector = Files.newBufferedReader(
                ARCHIVO, StandardCharsets.UTF_8)) {

            String linea;

            while ((linea = lector.readLine()) != null) {

                String[] datos = linea.split(";", -1);

                if (datos.length == 4) {
                    Contacto contacto = new Contacto(
                        datos[0],
                        datos[1],
                        datos[2],
                        datos[3]
                    );

                    contactos.add(contacto);
                } else {
                    throw new IOException(
                        "Se encontró un registro con formato incorrecto."
                    );
                }
            }
        }

        return contactos;
    }

    public void crearContacto(Contacto contacto) throws IOException {

        for (Contacto existente : leerContactos()) {
            if (existente.getTelefono().equals(contacto.getTelefono())) {
                throw new IllegalArgumentException(
                    "Ya existe un contacto con ese teléfono."
                );
            }
        }

        try (BufferedWriter escritor = Files.newBufferedWriter(
                ARCHIVO,
                StandardCharsets.UTF_8,
                StandardOpenOption.CREATE,
                StandardOpenOption.APPEND)) {

            escritor.write(contacto.toString());
            escritor.newLine();
        }
    }

    public boolean actualizarContacto(
            String telefonoBuscado,
            Contacto actualizado) throws IOException {

        List<Contacto> contactos = leerContactos();
        boolean encontrado = false;

        for (int i = 0; i < contactos.size(); i++) {

            if (contactos.get(i).getTelefono().equals(telefonoBuscado)) {

                contactos.set(i, actualizado);
                encontrado = true;
                break;
            }
        }

        if (encontrado) {
            guardarContactos(contactos);
        }

        return encontrado;
    }

    public boolean eliminarContacto(String telefono) throws IOException {

        List<Contacto> contactos = leerContactos();

        boolean eliminado = contactos.removeIf(
            contacto -> contacto.getTelefono().equals(telefono)
        );

        if (eliminado) {
            guardarContactos(contactos);
        }

        return eliminado;
    }

    private void guardarContactos(
            List<Contacto> contactos) throws IOException {

        try (BufferedWriter escritor = Files.newBufferedWriter(
                ARCHIVO,
                StandardCharsets.UTF_8,
                StandardOpenOption.CREATE,
                StandardOpenOption.TRUNCATE_EXISTING)) {

            for (Contacto contacto : contactos) {
                escritor.write(contacto.toString());
                escritor.newLine();
            }
        }
    }
}
