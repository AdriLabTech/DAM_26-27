"""
Actividad 6 — Operaciones aritméticas con broadcasting. (Voluntaria — ampliación ·
RA2.a) Crea un array de numpy con las notas de al menos 6 alumnos y súmales 0.5 puntos
a todas a la vez, sin usar ningún bucle. Muestra el array original y el corregido para
comprobar el resultado
"""
import numpy as np

mi_array = np.array([
    [4.5,7,10,8.2,5,9],
    [9,5,8.2,10,7,4.5],   
])

array_modificado = mi_array + 0.5

print(f"Array ANTES del bradcasting: \n", mi_array)
print(f"Array DESPUES del broadcasting: \n", array_modificado)