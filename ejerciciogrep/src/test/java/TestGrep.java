import org.junit.jupiter.api.Test;
import es.etg.dam.psp.ejerciciogrep.EjemploGrep;
import java.util.List;

class EjemploGrepTestSinAsserts {

    @Test
    void testFiltrarLineasCoincidentes() {
        String[] lineas = {
                "Me gusta PSP y java",
                "psp se programa en java",
                "es un módulo de DAM",
                "y se programa de forma concurrente en PSP",
                "PSP es programación."
        };

        List<String> resultado = EjemploGrep.filtrarLineasPorPatron(lineas, "psp");

        System.out.println("Resultado del filtrado por las líneas que contienen 'psp':");
        resultado.forEach(System.out::println);
    }

    @Test
    void testSinCoincidencias() {
        String[] lineas = {
                "Paquito el chocolatero",
                "Tres tristes tigres",
                "Era sé una vez"
        };

        List<String> resultado = EjemploGrep.filtrarLineasPorPatron(lineas, "psp");

        System.out.println("Resultado sin coincidencias:");
        resultado.forEach(System.out::println);
    }
}


