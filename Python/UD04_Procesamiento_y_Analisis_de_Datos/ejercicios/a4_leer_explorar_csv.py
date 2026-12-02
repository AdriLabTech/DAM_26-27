"""
Actividad 4 — Leer y explorar un CSV. (Obligatoria · RA2.a, c) Crea un archivo alumnos.csv
con al menos 8 filas (columnas: nombre, curso, nota, horas_estudio). Léelo con pandas y
muestra su head(), su shape y el resultado de info().
"""
import pandas as pd

fichero_csv = "../data/alumnos.csv"

print(f"Head: \n", pd.read_csv(fichero_csv).head)
print(f"Shape: \n", pd.read_csv(fichero_csv).shape)

print(f"Info: \n", pd.read_csv(fichero_csv).info())