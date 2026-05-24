# Ejercicio 19 - JavaFX

## Descripción

Este proyecto corresponde al ejercicio 19 del bloque BC5 de JavaFX.

El objetivo del ejercicio es crear una aplicación con una ventana principal que tenga un botón. Al pulsar ese botón, se abre una ventana secundaria con un mensaje.

## Tecnologías utilizadas

- Java
- JavaFX
- Maven
- IntelliJ IDEA

## Funcionamiento

La aplicación muestra una ventana principal con un botón llamado **Abrir ventana secundaria**.

Cuando el usuario pulsa el botón, se abre una nueva ventana con el mensaje:

```text
Esta es una ventana secundaria
```

La ventana secundaria también incluye un botón para cerrarla.

## Conceptos utilizados

- `Application`: clase base para crear aplicaciones JavaFX.
- `Stage`: representa una ventana.
- `Scene`: contenido visual que se muestra dentro de una ventana.
- `Label`: control utilizado para mostrar texto.
- `Button`: botón que ejecuta una acción.
- `VBox`: layout que organiza los elementos en vertical.
- `setOnAction`: método usado para ejecutar código al pulsar un botón.
- `Modality.APPLICATION_MODAL`: hace que la ventana secundaria tenga prioridad sobre la principal.
- `close`: método utilizado para cerrar una ventana.

## Estructura del proyecto

```text
Ejercicio19_JavaFX
 ├── pom.xml
 └── src
     └── main
         └── java
             └── org
                 └── example
                     └── Main.java
```

## Cómo ejecutar el proyecto

Para ejecutar el proyecto desde IntelliJ IDEA:

1. Abrir el proyecto en IntelliJ.
2. Sincronizar el archivo `pom.xml` con Maven.
3. Abrir el panel Maven.
4. Ejecutar:

```bash
mvn javafx:run
```

## Autor

Andrés Huéscar Fernández
