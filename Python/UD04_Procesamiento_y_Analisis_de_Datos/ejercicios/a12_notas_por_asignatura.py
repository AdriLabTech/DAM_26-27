"""
Actividad 12 — Notas por asignatura: medias con axis. (Voluntaria — ampliación · RA2.a)
Crea un array 2D de numpy con las notas de varios alumnos (filas) en varias asignaturas
(columnas). Calcula la media por alumno y la media por asignatura usando el parámetro
axis de mean().
"""
import numpy as np

notas = np.array([
    # Python | Java | BBDD
    [8, 7, 9], # Notas del alumno 0
    [8, 8, 7], # Notas del alumno 1
    [9, 4, 10],# Notas del alumno 2
    [5, 8, 3]  # Notas del alumno 3
])

media_alumnos = np.mean(notas, axis=1) # Axis=1 hace que trabajemos por filas

print(f"Media por alumnos: {media_alumnos}")

media_asignaturas = np.mean(notas, axis=0) # Axis=0 hace que trabajemos por columnas

print(f"Media por asignaturas: {media_asignaturas}")