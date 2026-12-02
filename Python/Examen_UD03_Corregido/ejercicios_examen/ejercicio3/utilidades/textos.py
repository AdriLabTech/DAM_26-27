# Adrian - X=8 Y=3
"""
Opción 3 — Lista de tareas con un paquete (3 puntos)

1. En utilidades/textos.py, escribe la función anadir(ruta, texto). Abre el fichero en
modo "a" y escribe el texto con un salto de línea al final.

2. En el mismo archivo, escribe la función contar(ruta):

    a) Abre el fichero para leer y devuelve cuántas líneas tiene.
    b) Si el fichero no existe, Python lanza FileNotFoundError. Captúralo dentro de la función y devuelve 0.
"""


# Añade una línea al final del fichero
def anadir(ruta, texto):
    # El modo "a" crea el fichero si no existe, así que no hace falta comprobarlo antes
    with open(ruta, "a", encoding="utf-8") as fichero:
        fichero.write(texto + "\n")


# Devuelve cuántas líneas tiene el fichero, o 0 si no existe
def contar(ruta):
    try:
        with open(ruta, "r", encoding="utf-8") as fichero:
            contador = 0
            for linea in fichero:
                contador += 1
            return contador
    except FileNotFoundError:
        # En el except va la CLASE de la excepción, no un objeto creado con paréntesis
        return 0
