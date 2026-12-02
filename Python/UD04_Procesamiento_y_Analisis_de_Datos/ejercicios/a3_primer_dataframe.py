"""
Actividad 3 — Tu primer DataFrame. (Obligatoria · RA2.a) Crea un DataFrame
manualmente (sin leer ningún archivo) con los datos de 4 alumnos: nombre, curso y nota.
Muéstralo por pantalla y consulta su shape.
"""
import pandas as pd

alumnos = pd.DataFrame({
    "nombre": ["Adrian", "Rafa", "Victor", "Sergio"],
    "curso": ["2DAM", "1DAM", "2DAM", "1DAW"],
    "nota": [9.58, 9.87, 7.23, 6.45],
})

print(alumnos)
print(f"Shape: {alumnos.shape}")