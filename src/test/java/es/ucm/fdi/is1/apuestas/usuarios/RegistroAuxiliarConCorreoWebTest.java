package es.ucm.fdi.is1.apuestas.usuarios;

import static org.assertj.core.api.Assertions.assertThat;
import static org.hamcrest.Matchers.containsString;
import static org.hamcrest.Matchers.not;
import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.csrf;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.redirectedUrl;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.test.context.TestPropertySource;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.transaction.annotation.Transactional;

/**
 * CA-11.5 y decisión 0008: aunque el registro auxiliar esté habilitado (como en el perfil nube), con un servidor de
 * correo configurado no existe. El registro es siempre con confirmación por correo y nadie puede quedarse con un
 * correo ajeno.
 */
@SpringBootTest
@AutoConfigureMockMvc
@TestPropertySource(properties = {"apuestas.registro.auxiliar-habilitado=true", "spring.mail.host=smtp.ejemplo.com"})
@Transactional
class RegistroAuxiliarConCorreoWebTest {

    @Autowired
    private MockMvc mvc;

    @Autowired
    private UsuarioRepository usuarios;

    @Test
    void conServidorDeCorreoElRegistroPideConfirmarElCorreo() throws Exception {
        mvc.perform(get("/registro"))
                .andExpect(status().isOk())
                .andExpect(content().string(not(containsString("Registro auxiliar"))));
        mvc.perform(get("/registro-auxiliar")).andExpect(redirectedUrl("/registro"));
    }

    @Test
    void conServidorDeCorreoNoSePuedeCrearUnaCuentaSinConfirmarElCorreo() throws Exception {
        mvc.perform(post("/registro-auxiliar").with(csrf())
                        .param("email", "ajeno@ucm.es")
                        .param("nombre", "Suplantador")
                        .param("password", "auxiliar123")
                        .param("confirmacion", "auxiliar123"))
                .andExpect(redirectedUrl("/registro"));

        assertThat(usuarios.findByEmail("ajeno@ucm.es")).isEmpty();
    }
}
