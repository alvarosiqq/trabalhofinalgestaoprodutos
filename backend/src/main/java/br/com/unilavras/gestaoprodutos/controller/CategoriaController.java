package br.com.unilavras.gestaoprodutos.controller;
import br.com.unilavras.gestaoprodutos.model.Categoria;import br.com.unilavras.gestaoprodutos.repository.CategoriaRepository;import jakarta.validation.Valid;import org.springframework.http.*;import org.springframework.web.bind.annotation.*;import java.util.*;
@RestController @RequestMapping("/api/categorias") public class CategoriaController {
 private final CategoriaRepository repo;public CategoriaController(CategoriaRepository r){repo=r;}
 @GetMapping public List<Categoria> listar(){return repo.findAll();}
 @PostMapping public ResponseEntity<Categoria> criar(@Valid @RequestBody Categoria c){return ResponseEntity.status(201).body(repo.save(c));}
 @PutMapping("/{id}") public ResponseEntity<Categoria> atualizar(@PathVariable Long id,@Valid @RequestBody Categoria c){return repo.findById(id).map(x->{x.setNome(c.getNome());x.setDescricao(c.getDescricao());return ResponseEntity.ok(repo.save(x));}).orElse(ResponseEntity.notFound().build());}
 @DeleteMapping("/{id}") public ResponseEntity<Void> excluir(@PathVariable Long id){if(!repo.existsById(id))return ResponseEntity.notFound().build();repo.deleteById(id);return ResponseEntity.noContent().build();}
}
