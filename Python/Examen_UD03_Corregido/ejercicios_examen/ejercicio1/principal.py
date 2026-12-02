# Adrian - X=8 Y=3
"""
Opción 1 — Sumar las ventas de un fichero (3 puntos)

2. En principal.py:

    a) Importa la función: from ventas import sumar.
    b) Pega los datos de la opción 1. Son las líneas que crean ventas.txt.
    c) Llama a sumar("ventas.txt") y muestra el total y el número de errores.
    d) Llama también a sumar("no_existe.txt") dentro de un try. Ese fichero no existe y Python lanza FileNotFoundError. Captúralo y muestra el mensaje de la salida.

Salida esperada con [X] = 7 e [Y] = 3 (con tus dígitos solo cambia el total):

Total: 280
Líneas con error: 1
No existe el fichero no_existe.txt
"""

# a) Importo la función
from ventas import sumar

# b) Datos de la opción 1: crean ventas.txt (12[X] -> 128 y 4[Y] -> 43)
# (reconstruidos: el bloque original del enunciado no está guardado)
with open("ventas.txt", "w", encoding="utf-8") as f:
    f.write("128\n80\nabc\n43\n30\n")

# c) Sumo el fichero que sí existe
total, errores = sumar("ventas.txt")
print(f"Total: {total}")
print(f"Líneas con error: {errores}")

# d) El fichero no existe: open (dentro de sumar) lanza FileNotFoundError y lo capturo aquí
try:
    sumar("no_existe.txt")
except FileNotFoundError:
    print("No existe el fichero no_existe.txt")
