# Documentación del programa EjemploGrep

El programa sirve para ver cómo ejecutar un comando externo (`grep`) desde Java, pasando texto a su entrada estándar y leyendo su salida. Está orientado a filtrar líneas que contengan la palabra en esta situación `"psp"` de manera indiferente de mayúsculas/minúsculas.

---

## Clase: `EjemploGrep`

Clase principal del programa que se encarga de ejecutar un proceso externo (`grep`) y procesar su entrada y salida.

### Atributos

- **`COMANDO_GREP`**  
  ```java
  private static final String[] COMANDO_GREP = {"grep", "-i", "psp"};

# Explicación del arreglo de texto en Java

La línea de código es:

```java
private static final String[] LINEAS_TEXTO = {
    "Me gusta PSP y java",
    "PSP se programa en java",
    "es un módulo de DAM",
    "y se programa de forma concurrente en PSP",
    "PSP es programación."
};
```
Tras definir estas líneas de texto, se ejecuta el comando grep en un proceso externo para filtrar las líneas que contienen "psp". Después de filtrar, se envía el texto de entrada al proceso mediante su OutputStream. Tras esto se leen las líneas filtradas desde la salida del proceso (InputStream) y se imprimen por consola. Esto para practicar a llamar a programas externos para ejecutarlos.

