"""
Actividad 1 — Primer array de numpy. (Obligatoria · RA2.a) Crea un array de numpy con
las notas de 5 alumnos, a tu elección. Calcula y muestra la media, el máximo, el mínimo, y
cuántas notas son iguales o superiores a 5.
"""
# Importamos numpy para trabajar con arrays y volumenes de datos
import numpy as np

# Declaramos un array con la funcion numpy.array()
mi_array = np.array([1,6,9,10,4])

# Media -> Metodo mean()
media = mi_array.mean()

# Maximo -> Metodo max()
maximo = mi_array.max()


# Minimo -> Metodo min()
minimo = mi_array.min()

# Usando la expresion mi_array[mi_array >= 5] obtengo el listado de numeros que cumplen la condicion
cantidad_aprobados = len(mi_array[mi_array >= 5])

# Mostramos los resultados
print(f"Media del array: {media}")
print(f"Maximo numero dentro del array: {maximo}")
print(f"Minimo numero dentro del array: {minimo}")
print(f"Cantidad de notas superiores o iguales a 5: {cantidad_aprobados}")
