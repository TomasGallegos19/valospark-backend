package Valospark.Valospark.controller;

import java.util.Map;
import java.util.Optional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import Valospark.Valospark.model.Usuario;
import Valospark.Valospark.repository.UsuarioRepository;
import Valospark.Valospark.security.JwtService;

@RestController
@RequestMapping("/api/v1/auth")
public class AuthController {

    @Autowired
    private UsuarioRepository usuarioRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Autowired
    private JwtService jwtService;

    @PostMapping("/register")
    public ResponseEntity<?> registrar(@RequestBody Usuario usuario) {
        if (usuarioRepository.findByCorreo(usuario.getCorreo()).isPresent()) {
            return new ResponseEntity<>("El correo ya está registrado.", HttpStatus.BAD_REQUEST);
        }
        usuario.setPassword(passwordEncoder.encode(usuario.getPassword()));
        if (usuario.getRol() == null || usuario.getRol().isBlank()) {
            usuario.setRol("CLIENTE");
        }
        Usuario guardado = usuarioRepository.save(usuario);
        return new ResponseEntity<>(guardado, HttpStatus.CREATED);
    }

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody Map<String, String> credenciales) {
        String correo = credenciales.get("correo");
        String password = credenciales.get("password");

        Optional<Usuario> userOpt = usuarioRepository.findByCorreo(correo);
        if (userOpt.isEmpty() || !passwordEncoder.matches(password, userOpt.get().getPassword())) {
            return new ResponseEntity<>("Credenciales incorrectas.", HttpStatus.UNAUTHORIZED);
        }

        Usuario user = userOpt.get();
        String token = jwtService.generarToken(user.getCorreo(), user.getRol());

        return new ResponseEntity<>(Map.of(
                "token", token,
                "id", user.getId(),
                "nombre", user.getNombre(),
                "correo", user.getCorreo(),
                "rol", user.getRol()
        ), HttpStatus.OK);
    }
}