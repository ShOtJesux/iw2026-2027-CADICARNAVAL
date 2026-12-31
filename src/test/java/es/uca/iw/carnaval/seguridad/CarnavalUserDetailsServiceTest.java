package es.uca.iw.carnaval.seguridad;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import es.uca.iw.carnaval.usuario.Rol;
import es.uca.iw.carnaval.usuario.Usuario;
import es.uca.iw.carnaval.usuario.UsuarioRepository;
import java.util.Optional;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.security.core.userdetails.UsernameNotFoundException;

@ExtendWith(MockitoExtension.class)
class CarnavalUserDetailsServiceTest {

    @Mock
    private UsuarioRepository usuarioRepository;

    @InjectMocks
    private CarnavalUserDetailsService userDetailsService;

    @Test
    void normalizaCorreoAntesDeBuscarloYAsignaRolDeUsuario() {
        when(usuarioRepository.findByCorreoIgnoreCase("usuario@example.com"))
            .thenReturn(Optional.of(new Usuario("usuario@example.com", "{bcrypt}hash", Rol.USUARIO)));

        var userDetails = userDetailsService.loadUserByUsername("  usuario@example.com  ");

        verify(usuarioRepository).findByCorreoIgnoreCase("usuario@example.com");
        assertEquals("usuario@example.com", userDetails.getUsername());
        assertEquals("{bcrypt}hash", userDetails.getPassword());
        assertEquals("ROLE_USUARIO", userDetails.getAuthorities().iterator().next().getAuthority());
    }

    @Test
    void asignaRolDeAdministrador() {
        when(usuarioRepository.findByCorreoIgnoreCase("admin@example.com"))
            .thenReturn(Optional.of(new Usuario("admin@example.com", "{bcrypt}hash", Rol.ADMINISTRADOR)));

        var userDetails = userDetailsService.loadUserByUsername("admin@example.com");

        assertEquals("ROLE_ADMINISTRADOR",
            userDetails.getAuthorities().iterator().next().getAuthority());
    }

    @Test
    void usuarioInexistenteLanzaUsernameNotFoundException() {
        when(usuarioRepository.findByCorreoIgnoreCase("ausente@example.com"))
            .thenReturn(Optional.empty());

        assertThrows(UsernameNotFoundException.class,
            () -> userDetailsService.loadUserByUsername("ausente@example.com"));
    }
}
