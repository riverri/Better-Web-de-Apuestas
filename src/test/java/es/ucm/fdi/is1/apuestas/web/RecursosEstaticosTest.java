package es.ucm.fdi.is1.apuestas.web;

import static org.assertj.core.api.Assertions.assertThat;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.header;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.security.test.context.support.WithMockUser;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.web.servlet.resource.ResourceUrlProvider;

/**
 * RNF-01: los archivos estáticos se sirven solo en /css y /js ({@link RecursosEstaticosConfig}), para que poner la
 * huella a los enlaces de una página no cueste una búsqueda en el jar por cada enlace.
 */
@SpringBootTest
@AutoConfigureMockMvc
class RecursosEstaticosTest {

    private static final Pattern SCRIPT = Pattern.compile("/js/comun-[0-9a-f]{32}\\.js");

    @Autowired
    private MockMvc mvc;
    @Autowired
    private ResourceUrlProvider huellas;

    /**
     * Con un manejador en /** (lo normal en Spring Boot), cada enlace de cada plantilla se buscaba como archivo
     * estático: el catálogo, con más de 200 enlaces, gastaba ahí el 61 % de su tiempo. Si alguien vuelve a activar
     * ese manejador (spring.web.resources.add-mappings), esta prueba falla.
     */
    @Test
    void soloLosEnlacesDeCssYJsSeBuscanComoArchivos() {
        assertThat(huellas.getHandlerMap().keySet()).containsExactlyInAnyOrder("/css/**", "/js/**");
        assertThat(huellas.getForLookupPath("/eventos/7/apostar")).isNull();
        assertThat(huellas.getForLookupPath("/css/estilos.css")).matches("/css/estilos-[0-9a-f]{32}\\.css");
    }

    @Test
    void losScriptsLlevanSuHuellaYElNavegadorLosGuardaUnAnio() throws Exception {
        String portada = mvc.perform(get("/")).andReturn().getResponse().getContentAsString();
        Matcher enlace = SCRIPT.matcher(portada);
        assertThat(enlace.find()).as("la portada enlaza /js/comun-<huella>.js").isTrue();

        mvc.perform(get(enlace.group()))
                .andExpect(status().isOk())
                .andExpect(header().string("Cache-Control", "max-age=31536000, public"));
        // El nombre sin huella sigue funcionando (un enlace antiguo o escrito a mano)
        mvc.perform(get("/js/comun.js")).andExpect(status().isOk());
    }

    /** Sin el manejador en /**, una dirección que no existe sigue siendo un 404 y no un error del servidor. */
    @Test
    @WithMockUser
    void unaDireccionQueNoExisteSigueDandoUn404() throws Exception {
        mvc.perform(get("/no-existe")).andExpect(status().isNotFound());
        mvc.perform(get("/css/no-existe.css")).andExpect(status().isNotFound());
        // Lo que hay en la raíz de static (nada) o en el classpath no se publica
        mvc.perform(get("/application.properties")).andExpect(status().isNotFound());
    }

    /** La web está solo en español: el idioma no depende del navegador ni del servidor. */
    @Test
    void lasPaginasSeAnuncianEnEspanolAunqueElNavegadorPidaIngles() throws Exception {
        mvc.perform(get("/eventos").header("Accept-Language", "en-US"))
                .andExpect(status().isOk())
                .andExpect(header().string("Content-Language", "es-ES"));
    }
}
