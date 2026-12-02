"""
Actividad 10 — Contar alumnos por curso. (Voluntaria — ampliación · RA2.c) A partir del
archivo de la actividad 4, cuenta cuántos alumnos hay de cada curso usando
value_counts() sobre la columna curso.
"""
import pandas as pd

fichero_act4 = "../data/alumnos.csv"

df = pd.DataFrame(pd.read_csv(fichero_act4))

print("Cantidad de alumnos de cada Curso: \n", df.value_counts("curso"))