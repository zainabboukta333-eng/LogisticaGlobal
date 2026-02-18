package org.example;

import java.io.File;
import org.w3c.dom.xpath.XPathNamespace;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    private static final String ARCHIVO_ENTRADA = "datos/envios_entrada.csv";
    private static final String ARCHIVO_VALIDOS = "datos/envios_validos.csv";
    private static final String ARCHIVO_ERRORES = "datos/errores.log";
    private static final String ARCHIVO_RESUMEN = "datos/resumen_kilos.txt";
    private static final String CARPETA_PROCESADOS = "datos/procesados";

    /// Caracter separador del CSV. En este proyecto usaremos ";" en vez de ","
    private static final String SEPARADOR = ";";

    static void main(String[] args) {
        System.out.println("===============================");
        System.out.println("Sistema de Procesamiento - Logistica Global S.A.");
        System.out.println("===============================");

        procesarArchivo();
    }
        /// METODO PRINCIPAL DE PROCESAMIENTO
        private static void procesarArchivo() {
            /// 1. Verificamos que existe la estructura de carpetas
            /// La clase File nos permite trabajar con rutas del sistema de archivos
            /// sin aún abrir ningún archivo.

            verificarEstructuraCarpetas();
            File archivoEntrada = new File(ARCHIVO_ENTRADA);

            if (!archivoEntrada.exists())
                System.out.println("ERROR: Archivo no encontrado -> " + ARCHIVO_ENTRADA);
                System.out.println("Por favor, coloque el archivo en la carpeta 'datos/'"); -> " + ARCHIVO_ENTRADA);

        }

        private static void verificarEstructuraCarpetas() {
            ///  IMPORTANTE: File solo representa la ruta, no abre ni crea nada todavía


        System.out.println("Archivo de entrada encontrada:" + ARCHIVO_ENTRADA);
        System.out.println("Iniciando procesamiento...\n:");




















        /// I/O: input, output







    }
}
