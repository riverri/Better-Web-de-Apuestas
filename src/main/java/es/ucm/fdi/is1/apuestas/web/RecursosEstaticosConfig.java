package es.ucm.fdi.is1.apuestas.web;

import java.util.List;

import org.springframework.boot.autoconfigure.web.WebProperties;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.CacheControl;
import org.springframework.web.servlet.config.annotation.ResourceHandlerRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;
import org.springframework.web.servlet.resource.VersionResourceResolver;

/**
 * Archivos estáticos (RNF-01): solo se sirven {@code /css/**} y {@code /js/**}, con la huella de su contenido en el
 * nombre ({@code /css/estilos-<huella>.css}) y un año de caché, como dice {@code application.properties}.
 *
 * <p>Lo normal en Spring Boot es un único manejador en {@code /**}, pero con las huellas activadas eso sale caro:
 * cada enlace que pinta una plantilla ({@code @{/eventos/7/apostar}}) pasa por {@code ResourceUrlProvider}, que
 * pregunta a todos los manejadores cuya ruta encaja si ese enlace es un archivo estático, para ponerle la huella.
 * Con {@code /**} encajan todos, así que cada enlace acababa en una búsqueda fallida dentro del jar. El catálogo
 * tiene más de 200 enlaces: el 61 % del tiempo de CPU de {@code GET /eventos} se iba en esas búsquedas.
 * Con las dos carpetas declaradas aquí (y {@code spring.web.resources.add-mappings=false}), un enlace que no empieza
 * por {@code /css/} o {@code /js/} se descarta al comparar la ruta, sin tocar el disco.
 */
@Configuration
public class RecursosEstaticosConfig implements WebMvcConfigurer {

    /** Carpetas de {@code src/main/resources/static} que se publican. */
    static final List<String> CARPETAS = List.of("css", "js");

    private final WebProperties.Resources propiedades;

    public RecursosEstaticosConfig(WebProperties propiedades) {
        this.propiedades = propiedades.getResources();
    }

    @Override
    public void addResourceHandlers(ResourceHandlerRegistry registro) {
        CacheControl cache = propiedades.getCache().getCachecontrol().toHttpCacheControl();
        for (String carpeta : CARPETAS) {
            var manejador = registro.addResourceHandler("/" + carpeta + "/**")
                    .addResourceLocations("classpath:/static/" + carpeta + "/");
            if (cache != null) {
                manejador.setCacheControl(cache);
            }
            // La caché de la cadena guarda la huella ya calculada de cada archivo (con devtools está apagada,
            // para ver los cambios del CSS sin reiniciar)
            manejador.resourceChain(propiedades.getChain().isCache())
                    .addResolver(new VersionResourceResolver().addContentVersionStrategy("/**"));
        }
    }
}
