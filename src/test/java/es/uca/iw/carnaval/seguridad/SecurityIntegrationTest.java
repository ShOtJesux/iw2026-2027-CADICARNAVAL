package es.uca.iw.carnaval.seguridad;

import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.csrf;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.redirectedUrl;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import es.uca.iw.carnaval.usuario.Rol;
import es.uca.iw.carnaval.usuario.Usuario;
import es.uca.iw.carnaval.usuario.UsuarioRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.mock.web.MockHttpSession;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.MvcResult;

@SpringBootTest
@AutoConfigureMockMvc
class SecurityIntegrationTest {

    private static final String PASSWORD = "Contrasena-segura-123";
    private static final String USUARIO_CORREO = "usuario-seguridad@example.com";

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private UsuarioRepository usuarioRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @BeforeEach
    void prepararUsuarios() {
        usuarioRepository.deleteAll();
        usuarioRepository.save(new Usuario(USUARIO_CORREO, passwordEncoder.encode(PASSWORD), Rol.USUARIO));
    }

    @Test
    void loginCorrectoCreaSesionYLoginIncorrectoRedirigeConErrorGenerico() throws Exception {
        mockMvc.perform(post("/login")
                .with(csrf())
                .param("username", USUARIO_CORREO)
                .param("password", PASSWORD))
            .andExpect(status().is3xxRedirection())
            .andExpect(redirectedUrl("/"));

        mockMvc.perform(post("/login")
                .with(csrf())
                .param("username", USUARIO_CORREO)
                .param("password", "incorrecta"))
            .andExpect(status().is3xxRedirection())
            .andExpect(redirectedUrl("/login?error"));

        mockMvc.perform(post("/login")
                .with(csrf())
                .param("username", "inexistente@example.com")
                .param("password", PASSWORD))
            .andExpect(status().is3xxRedirection())
            .andExpect(redirectedUrl("/login?error"));

        org.junit.jupiter.api.Assertions.assertEquals(
            "Correo o contraseña incorrectos",
            LoginView.crearI18nEspanol().getErrorMessage().getMessage());
    }

    @Test
    void rutaProtegidaRedirigeAlLoginYSesionQuedaInvalidadaTrasLogout() throws Exception {
        mockMvc.perform(get("/admin/ediciones"))
            .andExpect(status().is3xxRedirection())
            .andExpect(redirectedUrl("/login"));

        MockHttpSession session = iniciarSesion(USUARIO_CORREO);
        mockMvc.perform(post("/logout").session(session).with(csrf()))
            .andExpect(status().is3xxRedirection());

        mockMvc.perform(get("/agrupacion").session(session))
            .andExpect(status().is3xxRedirection())
            .andExpect(redirectedUrl("/login"));
    }

    private MockHttpSession iniciarSesion(String correo) throws Exception {
        MvcResult result = mockMvc.perform(post("/login")
                .with(csrf())
                .param("username", correo)
                .param("password", PASSWORD))
            .andExpect(status().is3xxRedirection())
            .andReturn();
        return (MockHttpSession) result.getRequest().getSession(false);
    }
}