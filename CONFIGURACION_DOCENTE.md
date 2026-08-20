# Configuración docente

Esta versión está diseñada para que un estudiante principiante pueda abrirla directamente en IntelliJ IDEA.

## Cambio principal

El repositorio es un **único proyecto Maven**.

No existe:

- módulo `main`;
- módulo `test`;
- `main.iml`;
- `test.iml`;
- configuración `.run` dependiente de nombres de módulos.

El estudiante no debe configurar dependencias entre módulos ni realizar `Rebuild Module`.

## Primera apertura

1. Abrir la carpeta.
2. IntelliJ detecta `pom.xml`.
3. Si aparece `Load Maven Project`, aceptarlo.
4. Ejecutar `Main`.
5. Ejecutar `ProgresoTestRunner`.

## GitHub

Convertir el repositorio publicado en `Template repository`.

## Tutor

El agente debe usar el resultado de `ProgresoTestRunner` como fuente de verdad y orientar una sola tarea por vez.
