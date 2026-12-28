    package es.uca.iw.carnaval.registro;

    import static org.junit.jupiter.api.Assertions.assertEquals;
    import static org.junit.jupiter.api.Assertions.assertNotEquals;
    import static org.junit.jupiter.api.Assertions.assertThrows;
    import static org.junit.jupiter.api.Assertions.assertTrue;
    import static org.mockito.Mockito.verify;
    import static org.mockito.Mockito.verifyNoInteractions;
    import static org.mockito.Mockito.verifyNoMoreInteractions;
    import static org.mockito.Mockito.when;

    import es.uca.iw.carnaval.usuario.Rol;
    import es.uca.iw.carnaval.usuario.Usuario;
    import es.uca.iw.carnaval.usuario.UsuarioRepository;
    import org.junit.jupiter.api.BeforeEach;
    import org.junit.jupiter.api.Test;
    import org.junit.jupiter.api.extension.ExtendWith;
    import org.mockito.Mock;
    import org.mockito.junit.jupiter.MockitoExtension;
    import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

    @ExtendWith(MockitoExtension.class)
    class RegistroServiceTest {

        @Mock
        private UsuarioRepository usuarioRepository;

        private RegistroService registroService;

        @BeforeEach
        void setUp() {
            registroService = new RegistroService(usuarioRepository, new BCryptPasswordEncoder());
        }

        @Test
        void registraUsuarioConCorreoNormalizadoYContrasenaHasheada() {
            when(usuarioRepository.existsByCorreoIgnoreCase("usuario@example.com")).thenReturn(false);
            when(usuarioRepository.save(org.mockito.ArgumentMatchers.any(Usuario.class)))
                .thenAnswer(invocation -> invocation.getArgument(0));

            Usuario usuario = registroService.registrarUsuario(" Usuario@Example.com ", "contrasena-segura");

            assertEquals("usuario@example.com", usuario.getCorreo());
            assertEquals(Rol.USUARIO, usuario.getRol());
            assertNotEquals("contrasena-segura", usuario.getContrasenaHash());
            verify(usuarioRepository).save(usuario);
            assertTrue(
                new BCryptPasswordEncoder().matches("contrasena-segura", usuario.getContrasenaHash())
            );
        }

        @Test
        void rechazaCorreoDuplicado() {
            when(usuarioRepository.existsByCorreoIgnoreCase("usuario@example.com")).thenReturn(true);

            assertThrows(
                IllegalArgumentException.class,
                () -> registroService.registrarUsuario("usuario@example.com", "contrasena-segura")
            );

            verify(usuarioRepository).existsByCorreoIgnoreCase("usuario@example.com");
            verifyNoMoreInteractions(usuarioRepository);
        }

        @Test
        void rechazaContrasenaCorta() {
            assertThrows(
                IllegalArgumentException.class,
                () -> registroService.registrarUsuario("usuario@example.com", "corta")
            );

            verifyNoInteractions(usuarioRepository);
        }
    }
