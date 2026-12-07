package es.ucm.fdi.is1.apuestas.api;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.client.SimpleClientHttpRequestFactory;
import org.springframework.test.util.ReflectionTestUtils;
import org.springframework.web.client.RestClient;

/**
 * N-19 (#66): las llamadas a la API tienen tiempo máximo de espera (5 s para conectar y 20 s de lectura), para que
 * una API que no contesta no deje colgadas las sincronizaciones.
 */
@SpringBootTest
class TiemposDeEsperaConfigTest {

    /** El mismo tipo de builder que Spring le da a {@link FootballDataCliente} (uno nuevo cada vez que se pide). */
    @Autowired
    private RestClient.Builder builder;

    @Test
    void elBuilderDeSpringLlevaLosTiemposDeEspera() {
        // Ni la fábrica ni el builder tienen getters de esto: se leen sus campos privados
        Object fabrica = ReflectionTestUtils.getField(builder, "requestFactory");

        assertThat(fabrica).isInstanceOf(SimpleClientHttpRequestFactory.class);
        assertThat(ReflectionTestUtils.getField(fabrica, "connectTimeout")).isEqualTo(5_000);
        assertThat(ReflectionTestUtils.getField(fabrica, "readTimeout")).isEqualTo(20_000);
    }
}
