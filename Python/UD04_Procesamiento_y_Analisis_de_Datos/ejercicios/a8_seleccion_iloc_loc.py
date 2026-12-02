"""
Actividad 8 — Selección con iloc y loc. (Voluntaria — ampliación · RA2.a) Sobre el
DataFrame de la actividad 7, selecciona las dos primeras filas usando iloc, y selecciona por
separado los productos con stock superior a 10 usando loc. Comenta en qué se diferencia
seleccionar por posición y seleccionar por etiqueta o condición
"""
import pandas as pd

diccionario_act7 = pd.DataFrame({
    "nombre": ["Carne", "Huevos", "Leche", "Pescado", "Pan"],
    "precio": [6.56, 2.3, 1.34, 4, 0.80],
    "stock": [3, 6, 12, 2, 11]
})

print(diccionario_act7.iloc[3])
print(diccionario_act7[diccionario_act7["stock"] > 10])