"""
Actividad 7 — Un DataFrame desde un diccionario. (Voluntaria — ampliación · RA2.a)
Crea un DataFrame a partir de un diccionario de listas (sin leer ningún archivo) con los
datos de al menos 5 productos: nombre, precio y stock. Consulta después sus atributos
columns y dtypes.
"""
import pandas as pd

diccionario = pd.DataFrame({
    "nombre": ["Carne", "Huevos", "Leche", "Pescado", "Pan"],
    "precio": [6.56, 2.3, 1.34, 4, 0.80],
    "stock": [3,6,12,2,7]
})

print(diccionario.columns)
print(diccionario.dtypes)