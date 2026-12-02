"""
Actividad 13 — Limpieza de un archivo con problemas. (Obligatoria · RA2.a) Crea un
archivo inventario.csv que contenga deliberadamente alguna fila con un valor vacío y
alguna fila duplicada. Escribe un programa que detecte cuántos valores nulos hay por
columna, elimine las filas duplicadas, y elimine (o rellene, justifica tu elección) las filas con
valores nulos.
"""
import pandas as pd

fichero_inventario = "../data/inventario.csv"

inventario = pd.read_csv(fichero_inventario)

nulos = inventario.isnull().sum()

print(f"Cantidad de valores nulos: \n{nulos}")

longitud_original = len(inventario)
# Borramos duplicados
inventario = inventario.drop_duplicates()

print(f"Cantidad de registros borrados: {longitud_original - len(inventario)}")

# Borramos los valores nulos
inventario = inventario.dropna()
print(f"Inventario limpio (sin NaN): \n{inventario}")