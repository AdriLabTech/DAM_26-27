# Adrian - X=8 Y=3
"""
Opción 3 — Lista de tareas con un paquete (3 puntos)

3. En principal.py:

    a) Importa las funciones: from utilidades.textos import anadir, contar.
    b) Pega los datos de la opción 3. Borran el fichero de pruebas anteriores y crean la lista tareas.
    c) Muestra Antes: y el resultado de contar(RUTA).
    d) Recorre la lista tareas y llama a anadir(RUTA, tarea) con cada una.
    e) Muestra Después: y el resultado de contar(RUTA).

Salida esperada (igual para todos):

Antes: 0
Después: 3
"""

# a) Importo las funciones tal como pide el enunciado
from utilidades.textos import anadir, contar

# b) Datos de la opción 3: borran el fichero anterior y crean la lista tareas
# (reconstruidos: el bloque original del enunciado no está guardado)
import os

RUTA = "tareas.txt"
if os.path.exists(RUTA):
    os.remove(RUTA)

tareas = ["Repasar el tema 8", "Hacer 3 ejercicios", "Entregar la práctica"]

# c) El fichero no existe todavía: contar captura FileNotFoundError y devuelve 0
print(f"Antes: {contar(RUTA)}")

# d) Recorro la lista y añado cada tarea
for tarea in tareas:
    anadir(RUTA, tarea)

# e)
print(f"Después: {contar(RUTA)}")
