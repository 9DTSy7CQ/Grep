package es.etg.dam.psp.ejerciciogrep;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.io.PrintWriter;

public class EjemploGrep {

    // Comando con su argumento
    private static final String[] COMANDO_GREP = {"grep", "-i", "psp"};

    private static final String[] LINEAS_TEXTO = {
        "Me gusta PSP y java",
        "PSP se programa en java",
        "es un módulo de DAM",
        "y se programa de forma concurrente en PSP",
        "PSP es programación."
    };

    private static final String MENSAJE_CONFIRMACIÓN = "salida del grep: ";

    public static void main(String[] args) throws IOException, InterruptedException {
        new EjemploGrep().ejecutar();
    }

    public void ejecutar() throws IOException, InterruptedException {
        Process proceso = crearProceso();
        escribirEntrada(proceso);
        leerSalida(proceso);
    }

    private Process crearProceso() throws IOException {
        return Runtime.getRuntime().exec(COMANDO_GREP);
    }

    private void escribirEntrada(Process proceso) throws IOException {
        try (PrintWriter pw = new PrintWriter(new OutputStreamWriter(proceso.getOutputStream()))) {
            for (String linea : LINEAS_TEXTO) {
                pw.println(linea);
            }
            pw.flush();
        }
    }

    // Lee la salida del proceso (las líneas que contienen "psp")
    private void leerSalida(Process proceso) throws IOException {
        try (BufferedReader br = new BufferedReader(new InputStreamReader(proceso.getInputStream()))) {
            String salida;
            while ((salida = br.readLine()) != null) {
                System.out.println(MENSAJE_CONFIRMACIÓN + salida);
            }
        }
    }
}
