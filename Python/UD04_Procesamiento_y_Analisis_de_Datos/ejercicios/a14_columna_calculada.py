"""
Actividad 14 — Columna calculada con apply(). (Voluntaria — ampliación · RA2.a) A partir
del archivo de la actividad 4, crea una nueva columna categoria que valga “Notable” si la
nota es igual o superior a 7, “Aprobado” si es igual o superior a 5, y “Suspenso” en el resto
de casos, usando una función propia junto con apply()
"""
import pandas as pd

fichero_act4 = "../data/alumnos.csv"

alumnos = pd.read_csv(fichero_act4)