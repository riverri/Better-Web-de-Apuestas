package es.ucm.fdi.is1.apuestas.web;

import static org.assertj.core.api.Assertions.assertThat;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.stream.Stream;

import org.junit.jupiter.api.Test;

/**
 * Accesibilidad de las plantillas que se puede comprobar sin navegador (HU-98): lo que axe marca como buenas
 * prácticas y que las reglas de WCAG de la CI no miran.
 */
class PlantillasAccesiblesTest {

    private static final Path PLANTILLAS = Path.of("src/main/resources/templates");
    /** Una cabecera de columna sin texto: el lector de pantalla no sabe decir qué hay en esa columna. */
    private static final Pattern CABECERA_VACIA = Pattern.compile("<th(?:\\s[^>]*)?>\\s*</th>");
    private static final Pattern TITULO = Pattern.compile("<h([1-6])[\\s>]");

    /** La columna de los botones lleva «Acciones» solo para lectores de pantalla (clase solo-lectores). */
    @Test
    void ningunaTablaTieneUnaCabeceraDeColumnaVacia() throws IOException {
        List<String> problemas = new ArrayList<>();
        try (Stream<Path> archivos = Files.walk(PLANTILLAS)) {
            for (Path archivo : archivos.filter(a -> a.toString().endsWith(".html")).toList()) {
                String html = Files.readString(archivo);
                Matcher m = CABECERA_VACIA.matcher(html);
                while (m.find()) {
                    int linea = html.substring(0, m.start()).split("\n", -1).length;
                    problemas.add(PLANTILLAS.relativize(archivo) + ":" + linea);
                }
            }
        }
        assertThat(problemas).as("cabeceras de columna (<th>) sin texto").isEmpty();
    }

    /** En la portada los títulos no se saltan niveles (de h1 a h3) y todo queda dentro de una región con nombre. */
    @Test
    void laPortadaNoSeSaltaNivelesDeTituloYSuCabeceraEsUnaRegion() throws IOException {
        String html = Files.readString(PLANTILLAS.resolve("index.html"));
        assertThat(html).contains("<section class=\"portada\" aria-labelledby=\"titulo-portada\">")
                .contains("<h1 id=\"titulo-portada\">");
        int anterior = 0;
        Matcher m = TITULO.matcher(html);
        while (m.find()) {
            int nivel = Integer.parseInt(m.group(1));
            assertThat(nivel).as("título h%d después de un h%d", nivel, anterior).isLessThanOrEqualTo(anterior + 1);
            anterior = nivel;
        }
    }
}
