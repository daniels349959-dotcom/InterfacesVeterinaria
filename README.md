# Clínica Huellas

**Autor** — Daniel García Gil · 2.º DAM

Aplicación de escritorio para gestionar mascotas, visitas y facturación. Los cambios se pierden al cerrar. Cada sesión comienza con seis mascotas y cuatro visitas de ejemplo.

## Requisitos

JDK 21 y Maven 3.9.9 o el Maven integrado en IntelliJ IDEA. Maven descarga JavaFX 21.0.6 y las dependencias en la primera ejecución.

## Ejecución en IntelliJ IDEA

1. Abre la carpeta que contiene `pom.xml` como proyecto Maven.
2. Selecciona el JDK 21 en **Project Structure → Project** y en **Settings → Build Tools → Maven → Runner**.
3. Recarga el proyecto desde el panel Maven y ejecuta **Plugins → javafx → javafx:run**.

## Ejecución en terminal

Desde la carpeta del proyecto, comprueba que Maven usa Java 21 y arranca la aplicación.

```sh
mvn -version
mvn javafx:run
```

## Organización

- `org.example.Main` abre la ventana principal y crea la única instancia de `ClinicaEnMemoria`.
- `modelo` contiene las mascotas y sus visitas.
- `datos` guarda la información en memoria, valida los formularios, filtra las mascotas y calcula los totales.
- `controlador` conecta las tres ventanas con los datos compartidos.
- En los recursos, `vista` contiene los FXML, `estilos` el CSS e `imagenes` el logo y el icono.

## Uso

Busca por nombre y filtra por especie. El resumen siempre incluye toda la clínica. Para dar de baja una mascota, selecciona su fila y confirma la eliminación de su historial.

En **Nueva mascota** rellena nombre, especie y dueño. El nacimiento y el teléfono son opcionales.

Selecciona una mascota y pulsa **Abrir ficha** para consultar su historial o registrar una visita con fecha, motivo e importe. Se admiten importes como 35,50 o 35.50.
