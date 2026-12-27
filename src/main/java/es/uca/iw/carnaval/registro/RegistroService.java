package es.uca.iw.carnaval.registro;

import es.uca.iw.carnaval.usuario.Rol;
import es.uca.iw.carnaval.usuario.Usuario;
import es.uca.iw.carnaval.usuario.UsuarioRepository;
import java.util.Locale;
import java.util.regex.Pattern;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class RegistroService {

    private static final Pattern FORMATO_CORREO = Pattern.compile(
        "^[A-Za-z0-9.!#$%&'*+/=?^_`{|}~-]+@[A-Za-z0-9](?:[A-Za-z0-9-]{0,61}[A-Za-z0-9])?(?:\\.[A-Za-z0-9](?:[A-Za-z0-9-]{0,61}[A-Za-z0-9])?)+$");
    private static final int LONGITUD_MINIMA_CONTRASENA = 8;

    private final UsuarioRepository usuarioRepository;
    private final PasswordEncoder passwordEncoder;

    public RegistroService(UsuarioRepository usuarioRepository, PasswordEncoder passwordEncoder) {
        this.usuarioRepository = usuarioRepository;
        this.passwordEncoder = passwordEncoder;
    }

    public Usuario registrarAgrupacion(String correo, String contrasena) {
        String correoNormalizado = normalizarCorreo(correo);
        if (correoNormalizado.isEmpty() || !FORMATO_CORREO.matcher(correoNormalizado).matches()) {
            throw new IllegalArgumentException("Introduce un correo electrónico válido.");
        }
        if (contrasena == null || contrasena.length() < LONGITUD_MINIMA_CONTRASENA) {
            throw new IllegalArgumentException("La contraseña debe tener al menos 8 caracteres.");
        }
        if (usuarioRepository.existsByCorreoIgnoreCase(correoNormalizado)) {
            throw new IllegalArgumentException("Ya existe una cuenta registrada con ese correo.");
        }

        Usuario usuario = new Usuario(
            correoNormalizado,
            passwordEncoder.encode(contrasena),
            Rol.AGRUPACION
        );
        return usuarioRepository.save(usuario);
    }

    private String normalizarCorreo(String correo) {
        return correo == null ? "" : correo.trim().toLowerCase(Locale.ROOT);
    }
}
