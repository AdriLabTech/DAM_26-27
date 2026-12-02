"""
Actividad 9 — Estadísticas descriptivas con describe(). (Voluntaria — ampliación · RA2.c)
A partir del archivo de la actividad 4, calcula las estadísticas descriptivas completas del
DataFrame con describe(). Añade un comentario interpretando qué indica la desviación
típica (std) de la columna nota.
"""
import pandas as pd

fichero_act4 = "../data/alumnos.csv"

df = pd.DataFrame(pd.read_csv(fichero_act4))

print("Descripcion del DataFrame: \n", df.describe())

# La desviacion tipica muestra cuanto se alejan las notas respecto a la media