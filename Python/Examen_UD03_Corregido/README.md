# Examen UD03 · Corregido

Versión corregida de [`Examen_UD03`](../Examen_UD03) (opciones 1 y 3) según las observaciones del profesor.

Cada `principal.py` se ejecuta desde su carpeta, porque crea los ficheros de datos en el directorio actual:

```bash
cd ejercicios_examen/ejercicio1 && python3 principal.py
cd ejercicios_examen/ejercicio3 && python3 principal.py
```

## Qué se corrigió

| Ejercicio | Error en el examen | Corrección |
|---|---|---|
| 1 | Se comprobaba `os.path.exists` y se lanzaba `FileNotFoundError` a mano | `open` lanza la excepción y `principal.py` la captura con `except FileNotFoundError:` |
| 1 | Salida con `[ERROR]:`, ruta propia y sin los datos del enunciado | Salida exacta, `sumar("ventas.txt")` y datos que crean el fichero |
| 3 | `except FileNotFoundError("...")` capturaba un objeto, no la clase → `TypeError` si falta el fichero | `except FileNotFoundError:` y `return 0` |
| 3 | `anadir` no escribía si el fichero no existía | Sin comprobación: el modo `"a"` ya crea el fichero |
| 3 | Las tareas se añadían a mano, una a una | `for tarea in tareas: anadir(RUTA, tarea)` |
| 3 | Import distinto, «Despues» sin tilde y una línea extra en la salida | `from utilidades.textos import anadir, contar` y salida exacta |

Los bloques de «datos de la opción» están reconstruidos a partir del enunciado, porque el original no se guardó.
