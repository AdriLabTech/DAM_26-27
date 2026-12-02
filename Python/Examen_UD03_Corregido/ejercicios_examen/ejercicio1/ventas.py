# Adrian - X=8 Y=3
"""
Opción 1 — Sumar las ventas de un fichero (3 puntos)

1. En ventas.py, escribe la función sumar(ruta):

    a) Abre el fichero con with y recórrelo línea a línea.
    b) Convierte cada línea con int(linea) y súmala a un total.
    c) Si la línea no es un número, int lanza ValueError. Captúralo y suma 1 a un contador de errores. El programa sigue con la línea siguiente.
    d) Al final, devuelve las dos cosas: return total, errores. La función no imprime nada.
"""


# Suma los números del fichero (uno por línea) y cuenta las líneas que no son números
def sumar(ruta):
    total = 0
    errores = 0

    # No compruebo si el fichero existe: si no existe, open lanza FileNotFoundError
    # y lo captura quien llama a la función (principal.py)
    with open(ruta, "r", encoding="utf-8") as fichero:
        for linea in fichero:
            try:
                total += int(linea)
            except ValueError:
                # La línea no es un número: la cuento como error y sigo con la siguiente
                errores += 1

    return total, errores
