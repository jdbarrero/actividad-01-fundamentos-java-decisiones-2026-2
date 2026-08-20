# Actividad 01 — Fundamentos de Java y decisiones

## ¿Qué vas a construir?

Un programa sencillo para calcular el cobro de un **parqueadero universitario**.

La actividad avanza paso a paso y trabaja:

- tipos primitivos y `String`;
- variables y constantes;
- `System.out`;
- operadores aritméticos;
- `Scanner`;
- decisiones simples y compuestas;
- decisiones anidadas;
- pensamiento computacional.

## EMPIEZA AQUÍ

### Paso 1. Abre el proyecto en IntelliJ IDEA

Abre la carpeta completa del repositorio. Este proyecto usa **Maven** mediante `pom.xml`.

Si IntelliJ muestra **Load Maven Project**, púlsalo. No debes crear módulos, dependencias ni configuraciones manuales.

El proyecto funciona con **JDK 17 o superior**.

### Paso 2. Ejecuta el programa inicial

Abre:

`src → main → java → edu.uniquindio.logica → Main`

IntelliJ puede mostrar `edu.uniquindio.logica` como un solo paquete.

Ejecuta `Main.main()` con el triángulo verde ▶. Debe aparecer:

```text
PARQUEADERO UNIVERSITARIO
Actividad 01 - Fundamentos de Java
```

### Paso 3. Revisa tu progreso

En el mismo paquete abre `ProgresoTestRunner` y ejecuta su `main()` con el triángulo verde ▶.

No necesitas terminal. El verificador muestra **una sola tarea pendiente a la vez**.

Ejemplo:

```text
ETAPA 1 — Tipos, variables y constantes
DÓNDE TRABAJAR: Parqueadero.java
PRIMERA TAREA PENDIENTE: Configurar TARIFA_CARRO.
PISTA: La tarifa del carro es 4000.0.
```

Corrige solamente esa tarea y vuelve a ejecutar `ProgresoTestRunner`.

### Paso 4. Usa el Tutor IA

Abre GitHub Copilot Chat, selecciona **Tutor Lógica Java** y escribe:

> Revisa mi progreso. No modifiques archivos. Guíame con la primera tarea pendiente.

El tutor debe indicarte siempre:

1. etapa actual;
2. dónde trabajar;
3. qué buscar;
4. una sola tarea;
5. pregunta orientadora;
6. una pista;
7. cómo comprobar tu avance.

## Caso práctico

Tipos de vehículo:

- `C` → carro;
- `M` → moto;
- `B` → bicicleta.

Tarifas:

- carro: `4000.0` por hora;
- moto: `2000.0` por hora;
- bicicleta: `0`.

Descuento:

- estudiante: `15 %`, solo cuando permanece entre 1 y 360 minutos.

La tarifa proporcional se calcula así:

`tarifa = minutos * tarifaHora / 60`

## Ruta de aprendizaje

### Etapa 1 — Tipos, variables y constantes

Archivo: `Parqueadero.java`

Primero trabajarás con:

```java
TARIFA_CARRO
TARIFA_MOTO
DESCUENTO_ESTUDIANTE
```

Luego con `crearFicha(...)`.

Ejemplo:

```java
crearFicha("ABC123", 'C', 90, true)
```

Resultado esperado:

`ABC123|C|90|true`

### Etapa 2 — Operadores y expresiones aritméticas

Completa `calcularTarifaBase(...)` y `calcularCambio(...)`.

### Etapa 3 — Scanner y entrada de datos

Archivo: `Main.java`.

Usa `Scanner`, `System.in` y `System.out` para solicitar placa, tipo, minutos y si es estudiante.

### Etapa 4 — Decisiones simples y compuestas

Completa `clasificarDuracion(...)` y `puedeAplicarDescuento(...)`.

Clasificación:

- minutos <= 0 → `INVALIDA`
- 1 a 60 → `CORTA`
- 61 a 180 → `MEDIA`
- más de 180 → `LARGA`

### Etapa 5 — Decisiones anidadas

Completa `calcularTarifaFinal(...)`.

Reglas:

- minutos <= 0 → `-1`;
- bicicleta → `0`;
- moto → tarifa de moto;
- carro → tarifa de carro;
- tipo desconocido → `-1`;
- aplica 15 % de descuento cuando corresponda.

Debes utilizar al menos una decisión dentro de otra decisión.

### Etapa 6 — Taller de decisiones

Integra todo en `Main.java`.

Ejemplo final:

```text
PARQUEADERO UNIVERSITARIO
Placa: ABC123
Tipo: C
Minutos: 90
¿Es estudiante?: true

Duración: MEDIA
Tarifa final: 5100.0
```

## Pensamiento computacional

Antes de escribir código identifica:

1. **Entradas**: ¿qué datos recibe?
2. **Proceso**: ¿qué debe calcular o decidir?
3. **Salida**: ¿qué debe producir?
4. **Casos de prueba**: escribe al menos dos ejemplos.

## Regla principal

No intentes completar toda la actividad de una vez.

**ProgresoTestRunner → corrige una tarea → vuelve a ejecutar.**
