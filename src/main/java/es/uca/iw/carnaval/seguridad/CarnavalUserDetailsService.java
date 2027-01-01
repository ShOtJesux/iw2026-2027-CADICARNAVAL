package es.uca.iw.carnaval.seguridad;

import es.uca.iw.carnaval.usuario.Usuario;
import es.uca.iw.carnaval.usuario.UsuarioRepository;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

@Service
public class CarnavalUserDetailsService implements UserDetailsService {

    private final UsuarioRepository usuarioRepository;

    public CarnavalUserDetailsService(UsuarioRepository usuarioRepository) {
        this.usuarioRepository = usuarioRepository;
    }

    @Override
    public UserDetails loadUserByUsername(String correo) throws UsernameNotFoundException {
        String correoNormalizado = correo == null ? "" : correo.trim();
        Usuario usuario = usuarioRepository.findByCorreoIgnoreCase(correoNormalizado)
            .orElseThrow(() -> new UsernameNotFoundException("No existe una cuenta con ese correo."));

        return User.withUsername(usuario.getCorreo())
            .password(usuario.getContrasenaHash())
            .roles(usuario.getRol().name())
            .build();
    }
}
