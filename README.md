 <p align="center">
   <img width="234" height="123" alt="download" src="https://github.com/user-attachments/assets/04d96b25-bd41-4d4e-a8ff-9e2b56a56aa6" />
</p>

<h1 align="center">Universidad Nacional de Colombia</h1>
<h3 align="center">Sede Medellín — Ingeniería de Sistemas</h3>

---

# Actividad 6 — Programación Orientada a Objetos (POO) - Java

Repositorio creado para el desarrollo de la sexta actividad de Programación Orientada a Objetos, enfocada en la implementación de interfaces gráficas y el manejo de archivos de texto mediante Java. El proyecto consiste en desarrollar un **Sistema de Gestión de Contactos** que permite realizar operaciones CRUD (Create, Read, Update y Delete), aplicando conceptos de programación orientada a objetos, encapsulamiento, validación de datos, manejo de excepciones, persistencia de información y diseño de interfaces gráficas.

## 📂 Estructura del Repositorio

El proyecto se encuentra organizado en una carpeta principal que contiene las clases necesarias para el funcionamiento del sistema:

* 📁 **`EJERCICIO_CRUD` — Sistema de Gestión de Contactos**
  * **Descripción:** Aplicación con interfaz gráfica desarrollada en Java Swing que permite registrar, consultar, actualizar y eliminar contactos. La información se almacena de manera persistente en un archivo de texto denominado `contactos.txt`.
  * **Funcionalidades incluidas:**
    * **Create:** Registro de nuevos contactos mediante nombre, apellido, teléfono y correo electrónico.
    * **Read:** Lectura de los contactos almacenados en el archivo de texto y visualización de los registros en una tabla.
    * **Update:** Modificación de la información de un contacto previamente seleccionado, utilizando su número de teléfono como identificador.
    * **Delete:** Eliminación de contactos seleccionados de la lista y actualización del archivo de almacenamiento.
    * **Validación de datos:** Verificación de campos obligatorios, formato del teléfono y estructura del correo electrónico.
    * **Control de duplicados:** Validación para evitar registrar dos contactos con el mismo número de teléfono.
    * **Persistencia de información:** Almacenamiento de los registros en `contactos.txt`, permitiendo conservar los datos incluso después de cerrar la aplicación.
  * **Archivos principales:**
    * `Contacto.java`: Define la estructura de los contactos mediante sus atributos, constructor, métodos de acceso y modificación.
    * `GestorContactos.java`: Implementa las operaciones CRUD y administra la lectura y escritura de información en el archivo de texto.
    * `VentanaPrincipal.java`: Contiene la interfaz gráfica, el formulario de registro, la tabla de contactos y los botones para ejecutar las operaciones.
    * `Principal.java`: Contiene el método principal e inicia la aplicación.

* 📄 **`contactos.txt` — Archivo de almacenamiento**
  * **Descripción:** Archivo de texto utilizado para almacenar los registros de los contactos.
  * **Formato de almacenamiento:** Cada contacto se guarda en una línea, separando sus atributos mediante punto y coma (`;`).
  * **Ejemplo:** `Nombre;Apellido;Telefono;Correo`

---

## 🛠️ Tecnologías Utilizadas

* **Lenguaje:** Java
* **Paradigma:** Programación Orientada a Objetos (POO)
* **Interfaces gráficas:** Java Swing
* **Bibliotecas:** Java AWT, Java I/O, Java NIO y Java Collections Framework
* **Almacenamiento:** Archivos de texto (`.txt`)
* **Entorno de desarrollo:** Visual Studio Code
* **Control de versiones y repositorios:** Git y GitHub
* **Diagramas:** UML (diagrama de clases y diagrama de casos de uso)

---

## 📚 Conceptos de POO Aplicados

* **Clases:** Se utilizan las clases `Contacto`, `GestorContactos`, `VentanaPrincipal` y `Principal` para organizar las responsabilidades del sistema.
* **Atributos:** Se almacenan los datos de cada contacto, incluyendo nombre, apellido, teléfono y correo electrónico.
* **Métodos:** Implementan las operaciones de registro, consulta, actualización y eliminación de contactos.
* **Constructores:** Inicializan los objetos `Contacto` con la información correspondiente.
* **Objetos:** Se crean instancias de `Contacto` para representar los registros administrados por la aplicación.
* **Encapsulamiento:** Se utilizan atributos privados y métodos públicos para controlar el acceso y la modificación de la información.
* **Persistencia de datos:** Se utiliza un archivo de texto para conservar los registros entre diferentes ejecuciones del programa.
* **Manejo de archivos:** Se implementan clases como `BufferedReader`, `BufferedWriter` y `Files` para realizar operaciones de lectura y escritura.
* **Colecciones:** Se utiliza `ArrayList` mediante la interfaz `List` para almacenar temporalmente los contactos durante las operaciones de consulta, actualización y eliminación.
* **Interfaces gráficas:** Se utiliza Java Swing para construir formularios, tablas, botones y ventanas de interacción.
* **Validación de datos:** Se comprueba que los campos estén completos y que el teléfono y el correo electrónico cumplan con los formatos establecidos.
* **Manejo de excepciones:** Se utilizan excepciones como `IOException` e `IllegalArgumentException` para controlar errores durante la manipulación de archivos y la validación de información.
* **Operaciones CRUD:** Se implementan las cuatro operaciones fundamentales para la administración de registros: Create, Read, Update y Delete.
* **Diagramas UML:** Se representan la estructura de las clases, sus relaciones y las interacciones del usuario con el sistema mediante diagramas de clases y casos de uso.

---

**Requisito:** tener instalado el JDK de Java y configurada la variable `PATH` para utilizar `javac` y `java` desde la terminal.

---

## 👨‍🏫 Docente

* Walter Hugo Arboleda Mazo — Ingeniería de Sistemas

## 👨‍💻 Autor

* **Estudiante:** Emanuel Cuervo Villegas — Ingeniería de Sistemas
