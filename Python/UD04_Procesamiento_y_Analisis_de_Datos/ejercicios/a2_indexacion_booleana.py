"""
Actividad 2 — Indexación booleana con numpy. (Voluntaria — ampliación · RA2.a) A
partir de un array de numpy con al menos 8 notas, muestra por separado las notas
aprobadas y las suspensas usando indexación booleana. Después, sustituye en el propio
array los valores menores que 5 por un 0, y calcula la desviación típica del array
resultante
"""
import numpy as np

mi_array = np.array([10,3,5,7,8,4,6,4])

# Mostramos el array ANTES de sustituir los valores menores de 5
print(f"Array: {mi_array}")

# Notas aprobadas
aprobados = mi_array[mi_array >= 5]
print(f"Aprobados: {aprobados}")

# Notas suspensas
suspensos = mi_array[mi_array < 5]
print(f"Suspensos: {suspensos}")

# Sustituimos los valores menores de 5 por 0
mi_array[mi_array < 5] = 0

# Mostramos el nuevo array
print(f"Nuevo array: {mi_array}")
