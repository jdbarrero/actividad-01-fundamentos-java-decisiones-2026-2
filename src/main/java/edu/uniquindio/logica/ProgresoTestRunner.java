package edu.uniquindio.logica;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.lang.reflect.Modifier;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;

public class ProgresoTestRunner {

    private record Tarea(
            int etapa,
            String nombreEtapa,
            String archivo,
            String tarea,
            String pista,
            boolean superada
    ) {}

    public static void main(String[] args) {
        boolean mostrarTodas = args.length > 0 && "--all".equals(args[0]);
        Tarea[] tareas = crearTareas();

        System.out.println();
        System.out.println("============================================================");
        System.out.println("ACTIVIDAD 01 — FUNDAMENTOS DE JAVA Y DECISIONES");
        System.out.println("Verificación paso a paso");
        System.out.println("============================================================");

        boolean hayPendientes = false;

        for (Tarea tarea : tareas) {
            if (!tarea.superada()) {
                hayPendientes = true;
                mostrarTarea(tarea);
                if (!mostrarTodas) {
                    System.exit(1);
                }
            }
        }

        if (!hayPendientes) {
            System.out.println();
            System.out.println("✅ TODAS LAS ETAPAS FUERON SUPERADAS.");
            System.out.println("Ejecuta Main.java con varios casos y completa PROGRESO.md.");
            System.exit(0);
        }

        System.exit(1);
    }

    private static void mostrarTarea(Tarea t) {
        System.out.println();
        System.out.println("------------------------------------------------------------");
        System.out.println("ETAPA " + t.etapa() + " — " + t.nombreEtapa());
        System.out.println();
        System.out.println("DÓNDE TRABAJAR:");
        System.out.println(t.archivo());
        System.out.println();
        System.out.println("PRIMERA TAREA PENDIENTE:");
        System.out.println(t.tarea());
        System.out.println();
        System.out.println("PISTA:");
        System.out.println(t.pista());
        System.out.println();
        System.out.println("👉 Corrige solamente esta tarea y vuelve a ejecutar ProgresoTestRunner.");
    }

    private static Tarea[] crearTareas() {
        return new Tarea[] {
                new Tarea(
                        1,
                        "Tipos, variables y constantes",
                        "src → main → java → edu.uniquindio.logica → Parqueadero",
                        "Configura la constante TARIFA_CARRO.",
                        "La tarifa del carro es 4000.0 y la constante ya está declarada como double.",
                        comprobarConstante("TARIFA_CARRO", 4000.0)
                ),
                new Tarea(
                        1,
                        "Tipos, variables y constantes",
                        "src → main → java → edu.uniquindio.logica → Parqueadero",
                        "Configura la constante TARIFA_MOTO.",
                        "La tarifa de la moto es 2000.0.",
                        comprobarConstante("TARIFA_MOTO", 2000.0)
                ),
                new Tarea(
                        1,
                        "Tipos, variables y constantes",
                        "src → main → java → edu.uniquindio.logica → Parqueadero",
                        "Configura la constante DESCUENTO_ESTUDIANTE.",
                        "15 % expresado como número decimal es 0.15.",
                        comprobarConstante("DESCUENTO_ESTUDIANTE", 0.15)
                ),
                new Tarea(
                        1,
                        "Tipos, variables y constantes",
                        "src → main → java → edu.uniquindio.logica → Parqueadero",
                        "Completa el método crearFicha(...).",
                        "Debe retornar un String con placa, tipo, minutos y estudiante separados por |.",
                        "ABC123|C|90|true".equals(
                                Parqueadero.crearFicha("ABC123", 'C', 90, true)
                        )
                ),
                new Tarea(
                        2,
                        "Operadores y expresiones aritméticas",
                        "src → main → java → edu.uniquindio.logica → Parqueadero",
                        "Completa calcularTarifaBase(...).",
                        "Usa minutos * tarifaHora / 60.0.",
                        casiIgual(Parqueadero.calcularTarifaBase(90, 4000.0), 6000.0)
                                && casiIgual(Parqueadero.calcularTarifaBase(30, 2000.0), 1000.0)
                ),
                new Tarea(
                        2,
                        "Operadores y expresiones aritméticas",
                        "src → main → java → edu.uniquindio.logica → Parqueadero",
                        "Completa calcularCambio(...).",
                        "El cambio es el dinero recibido menos el total a pagar.",
                        casiIgual(Parqueadero.calcularCambio(10000.0, 6000.0), 4000.0)
                ),
                new Tarea(
                        3,
                        "Scanner y entrada de datos",
                        "src → main → java → edu.uniquindio.logica → Main",
                        "Usa Scanner para leer y mostrar placa, tipo, minutos y estudiante.",
                        "Crea new Scanner(System.in) y usa sus métodos de lectura.",
                        comprobarScanner()
                ),
                new Tarea(
                        4,
                        "Decisiones simples y compuestas",
                        "src → main → java → edu.uniquindio.logica → Parqueadero",
                        "Completa clasificarDuracion(...).",
                        "Usa if / else if / else con los límites del README.",
                        "INVALIDA".equals(Parqueadero.clasificarDuracion(0))
                                && "CORTA".equals(Parqueadero.clasificarDuracion(45))
                                && "MEDIA".equals(Parqueadero.clasificarDuracion(120))
                                && "LARGA".equals(Parqueadero.clasificarDuracion(240))
                ),
                new Tarea(
                        4,
                        "Decisiones simples y compuestas",
                        "src → main → java → edu.uniquindio.logica → Parqueadero",
                        "Completa puedeAplicarDescuento(...).",
                        "Debe cumplirse que sea estudiante, minutos > 0 y minutos <= 360.",
                        Parqueadero.puedeAplicarDescuento(true, 120)
                                && !Parqueadero.puedeAplicarDescuento(false, 120)
                                && !Parqueadero.puedeAplicarDescuento(true, 400)
                ),
                new Tarea(
                        5,
                        "Decisiones anidadas",
                        "src → main → java → edu.uniquindio.logica → Parqueadero",
                        "Completa calcularTarifaFinal(...).",
                        "Primero decide el tipo de vehículo y, dentro de carro o moto, decide si aplica descuento.",
                        comprobarTarifaFinal()
                ),
                new Tarea(
                        6,
                        "Taller de decisiones e integración",
                        "src → main → java → edu.uniquindio.logica → Main",
                        "Integra la clasificación y la tarifa final en la salida del programa.",
                        "Después de leer los datos, llama a clasificarDuracion y calcularTarifaFinal.",
                        comprobarIntegracion()
                )
        };
    }

    private static boolean comprobarConstante(String nombre, double esperado) {
        try {
            var campo = Parqueadero.class.getDeclaredField(nombre);
            int modificadores = campo.getModifiers();
            double valor = campo.getDouble(null);
            return Modifier.isStatic(modificadores)
                    && Modifier.isFinal(modificadores)
                    && casiIgual(valor, esperado);
        } catch (Exception e) {
            return false;
        }
    }

    private static boolean comprobarScanner() {
        try {
            String fuente = Files.readString(
                    Path.of("src/main/java/edu/uniquindio/logica/Main.java"),
                    StandardCharsets.UTF_8
            );

            if (!fuente.contains("new Scanner") || !fuente.contains("System.in")) {
                return false;
            }

            String salida = ejecutarMain("ABC123\nC\n90\ntrue\n");

            return salida.contains("ABC123")
                    && salida.contains("C")
                    && salida.contains("90")
                    && salida.toLowerCase().contains("true");
        } catch (Exception e) {
            return false;
        }
    }

    private static boolean comprobarTarifaFinal() {
        boolean valores =
                casiIgual(Parqueadero.calcularTarifaFinal('C', 90, false), 6000.0)
                && casiIgual(Parqueadero.calcularTarifaFinal('C', 90, true), 5100.0)
                && casiIgual(Parqueadero.calcularTarifaFinal('M', 60, false), 2000.0)
                && casiIgual(Parqueadero.calcularTarifaFinal('M', 60, true), 1700.0)
                && casiIgual(Parqueadero.calcularTarifaFinal('B', 120, true), 0.0)
                && casiIgual(Parqueadero.calcularTarifaFinal('X', 60, false), -1.0)
                && casiIgual(Parqueadero.calcularTarifaFinal('C', 0, true), -1.0);

        if (!valores) {
            return false;
        }

        try {
            String fuente = Files.readString(
                    Path.of("src/main/java/edu/uniquindio/logica/Parqueadero.java"),
                    StandardCharsets.UTF_8
            );

            int inicio = fuente.indexOf("calcularTarifaFinal");
            if (inicio < 0) {
                return false;
            }

            String metodo = fuente.substring(inicio);
            return contarOcurrencias(metodo, "if") >= 2;
        } catch (Exception e) {
            return false;
        }
    }

    private static boolean comprobarIntegracion() {
        try {
            String fuente = Files.readString(
                    Path.of("src/main/java/edu/uniquindio/logica/Main.java"),
                    StandardCharsets.UTF_8
            );
            String salida = ejecutarMain("ABC123\nC\n90\ntrue\n");

            return fuente.contains("clasificarDuracion")
                    && fuente.contains("calcularTarifaFinal")
                    && salida.contains("MEDIA")
                    && salida.contains("5100");
        } catch (Exception e) {
            return false;
        }
    }

    private static String ejecutarMain(String entrada) {
        var originalIn = System.in;
        var originalOut = System.out;

        try {
            ByteArrayInputStream in = new ByteArrayInputStream(
                    entrada.getBytes(StandardCharsets.UTF_8)
            );
            ByteArrayOutputStream out = new ByteArrayOutputStream();

            System.setIn(in);
            System.setOut(new PrintStream(out, true, StandardCharsets.UTF_8));
            Main.main(new String[0]);
            return out.toString(StandardCharsets.UTF_8);
        } finally {
            System.setIn(originalIn);
            System.setOut(originalOut);
        }
    }

    private static int contarOcurrencias(String texto, String palabra) {
        int contador = 0;
        int posicion = 0;

        while ((posicion = texto.indexOf(palabra, posicion)) >= 0) {
            contador++;
            posicion += palabra.length();
        }

        return contador;
    }

    private static boolean casiIgual(double a, double b) {
        return Math.abs(a - b) < 0.0001;
    }
}
