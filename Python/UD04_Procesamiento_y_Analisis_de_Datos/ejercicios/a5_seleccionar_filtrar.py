"""
Actividad 5 — Seleccionar y filtrar. (Obligatoria · RA2.a) A partir del archivo de la
actividad 4, muestra solo la columna nota, y después muestra únicamente las filas de los
alumnos aprobados (nota igual o superior a 5).
"""
import pandas as pd

fichero_csv = "../data/alumnos.csv"

df = pd.read_csv(fichero_csv)

print(f"Notas: \n", df["nota"])
print(f"Aprobados: \n", df[df["nota"] > 5])