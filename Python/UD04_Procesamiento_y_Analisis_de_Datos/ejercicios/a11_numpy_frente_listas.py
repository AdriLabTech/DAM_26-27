"""
Actividad 11 — numpy frente a listas: una comparativa de tiempo. (Voluntaria —
ampliación · RA2.a) Usando el módulo time, compara el tiempo que tarda en calcularse la
media de una lista de Python normal con 100000 números frente a un array de numpy
equivalente. Comenta la diferencia observada
"""
import numpy as np
import time as tm
import random as rnd

def nuevo_numero_random(min=1, max=100):
    return int((rnd.random() * max - min) + min)

# Vamos a generar una lista de 100_000 numeros
mi_gran_lista = []
for i in range(0, 100_000):
    mi_gran_lista.append(nuevo_numero_random())

tiempo_inicio_normal = tm.perf_counter()
media_normal = sum(mi_gran_lista) / len(mi_gran_lista)
tiempo_final_normal = tm.perf_counter()
print(f"Tiempo en calcular la media: {(tiempo_final_normal - tiempo_inicio_normal):.4f}. Media: {media_normal}")

mi_segunda_gran_lista = np.array(mi_gran_lista)

tiempo_inicio_numpy = tm.perf_counter()
media_pandas = mi_segunda_gran_lista.mean()
tiempo_final_numpy = tm.perf_counter()

print(f"Tiempo en calcular la media (Numpy): {(tiempo_final_numpy - tiempo_inicio_numpy):.4f}. Media: {media_pandas}")