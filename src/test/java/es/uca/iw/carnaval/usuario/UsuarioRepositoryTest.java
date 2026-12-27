package es.uca.iw.carnaval.usuario;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
class UsuarioRepositoryTest {

    @Autowired
    private UsuarioRepository usuarioRepository;

    @Test
    void persisteUsuarioConRol() {
        Usuario guardado = usuarioRepository.saveAndFlush(
            new Usuario("agrupacion@example.com", "$2a$hash", Rol.AGRUPACION)
        );

        assertNotNull(guardado.getId());
        Usuario recuperado = usuarioRepository.findByCorreoIgnoreCase("AGRUPACION@example.com").orElseThrow();
        assertEquals("agrupacion@example.com", recuperado.getCorreo());
        assertEquals("$2a$hash", recuperado.getContrasenaHash());
        assertEquals(Rol.AGRUPACION, recuperado.getRol());
    }
}
