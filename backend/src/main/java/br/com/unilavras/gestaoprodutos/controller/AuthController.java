package br.com.unilavras.gestaoprodutos.controller;
import br.com.unilavras.gestaoprodutos.dto.*; import br.com.unilavras.gestaoprodutos.model.Usuario; import br.com.unilavras.gestaoprodutos.repository.UsuarioRepository; import br.com.unilavras.gestaoprodutos.security.JwtService; import jakarta.validation.Valid; import org.springframework.http.*; import org.springframework.security.crypto.password.PasswordEncoder; import org.springframework.web.bind.annotation.*; import java.util.Map;
@RestController @RequestMapping("/auth") public class AuthController {
 private final UsuarioRepository users; private final PasswordEncoder encoder; private final JwtService jwt;
 public AuthController(UsuarioRepository u,PasswordEncoder e,JwtService j){users=u;encoder=e;jwt=j;}
 @PostMapping("/register") public ResponseEntity<?> register(@Valid @RequestBody RegisterRequest r){if(users.existsByEmail(r.getEmail()))return ResponseEntity.badRequest().body(Map.of("message","E-mail já cadastrado"));Usuario u=new Usuario();u.setNome(r.getNome());u.setEmail(r.getEmail());u.setSenha(encoder.encode(r.getSenha()));users.save(u);return ResponseEntity.status(201).body(Map.of("message","Usuário cadastrado com sucesso"));}
 @PostMapping("/login") public ResponseEntity<?> login(@Valid @RequestBody AuthRequest r){var u=users.findByEmail(r.getEmail());if(u.isEmpty()||!encoder.matches(r.getSenha(),u.get().getSenha()))return ResponseEntity.status(401).body(Map.of("message","E-mail ou senha inválidos"));return ResponseEntity.ok(Map.of("token",jwt.generate(u.get().getEmail()),"nome",u.get().getNome()));}
}
