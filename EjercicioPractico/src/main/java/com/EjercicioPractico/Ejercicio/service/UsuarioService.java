package com.EjercicioPractico.Ejercicio.service;

import com.EjercicioPractico.Ejercicio.domain.Rol;
import com.EjercicioPractico.Ejercicio.domain.Usuario;
import com.EjercicioPractico.Ejercicio.repository.RolRepository;
import com.EjercicioPractico.Ejercicio.repository.UsuarioRepository;
import java.util.List;
import java.util.Optional;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 *
 * @author abbyc
 */
@Service
public class UsuarioService {

    private final UsuarioRepository usuarioRepository;
    private final RolRepository rolRepository;
    private final PasswordEncoder passwordEncoder;
    private final CorreoService correoService;

    public UsuarioService(UsuarioRepository usuarioRepository,
            RolRepository rolRepository,
            PasswordEncoder passwordEncoder,
            CorreoService correoService) {
        this.usuarioRepository = usuarioRepository;
        this.rolRepository = rolRepository;
        this.passwordEncoder = passwordEncoder;
        this.correoService = correoService;
    }

    @Transactional(readOnly = true)
    public List<Usuario> getUsuarios() {
        return usuarioRepository.findAll();
    }

    @Transactional(readOnly = true)
    public Optional<Usuario> getUsuario(Long id) {
        return usuarioRepository.findById(id);
    }

    @Transactional(readOnly = true)
    public Optional<Usuario> getUsuarioPorEmail(String email) {
        return usuarioRepository.findByEmail(email);
    }

    @Transactional
    public Usuario save(Usuario usuario) {

        boolean esNuevo = (usuario.getId() == null);

        if (usuario.getPassword() != null && !usuario.getPassword().isEmpty()) {
            usuario.setPassword(passwordEncoder.encode(usuario.getPassword()));
        }

        if (usuario.getRol() != null && usuario.getRol().getId() != null) {
            Rol rol = rolRepository.findById(usuario.getRol().getId())
                    .orElseThrow(() -> new RuntimeException("Rol no encontrado"));
            usuario.setRol(rol);
        }

        Usuario saved = usuarioRepository.save(usuario);

        if (esNuevo) {
            try {
                String html = """
                    <div style="font-family: Arial, sans-serif;">
                        <h2>Bienvenido</h2>
                        <p>Se ha creado tu cuenta de anera exitosa.</p>
                        <hr>
                        <p><strong>Correo:</strong> %s</p>
                        <p><strong>Nombre:</strong> %s</p>
                        <p><strong>Rol:</strong> %s</p>
                        <hr>
                        <p>Esta es en la plataforma de Eventos</p>
                    </div>
                    """.formatted(
                        saved.getNombre(),
                        saved.getEmail(),
                        saved.getNombre(),
                        saved.getRol().getNombre()
                );

                correoService.enviarCorreoHtml(
                        saved.getEmail(),
                        "Bienvenido a la plataforma de Eventos",
                        html
                );

            } catch (Exception e) {
                System.err.println("Error al enviar correo: " + e.getMessage());
            }
        }

        return saved;
    }

    @Transactional
    public void delete(Long id) {

        if (!usuarioRepository.existsById(id)) {
            throw new IllegalArgumentException(
                    "El user con la identificación " + id + " no es existente.");
        }

        usuarioRepository.deleteById(id);
    }


    @Transactional(readOnly = true)
    public List<Usuario> buscarPorRol(String rolNombre) {

        if (rolNombre.startsWith("ROLE_")) {
            rolNombre = rolNombre.replace("ROLE_", "");
        }

        return usuarioRepository.findByRolNombre(rolNombre);
    }

    @Transactional(readOnly = true)
    public List<Rol> getRoles() {
        return rolRepository.findAll();
    }
}
