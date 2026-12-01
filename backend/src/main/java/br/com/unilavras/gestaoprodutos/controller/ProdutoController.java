package br.com.unilavras.gestaoprodutos.controller;
import br.com.unilavras.gestaoprodutos.model.*;import br.com.unilavras.gestaoprodutos.repository.*;import jakarta.validation.Valid;import org.springframework.http.*;import org.springframework.web.bind.annotation.*;import java.util.*;
@RestController @RequestMapping("/api/produtos") public class ProdutoController {
 private final ProdutoRepository produtos;private final CategoriaRepository categorias;public ProdutoController(ProdutoRepository p,CategoriaRepository c){produtos=p;categorias=c;}
 @GetMapping public List<Produto> listar(){return produtos.findAll();}
 @GetMapping("/{id}") public ResponseEntity<Produto> buscar(@PathVariable Long id){return produtos.findById(id).map(ResponseEntity::ok).orElse(ResponseEntity.notFound().build());}
 @PostMapping public ResponseEntity<?> criar(@Valid @RequestBody Produto p){if(p.getCategoria()!=null&&p.getCategoria().getId()!=null){var c=categorias.findById(p.getCategoria().getId());if(c.isEmpty())return ResponseEntity.badRequest().body(Map.of("message","Categoria não encontrada"));p.setCategoria(c.get());}return ResponseEntity.status(201).body(produtos.save(p));}
 @PutMapping("/{id}") public ResponseEntity<?> atualizar(@PathVariable Long id,@Valid @RequestBody Produto p){return produtos.findById(id).map(old->{old.setNome(p.getNome());old.setDescricao(p.getDescricao());old.setPreco(p.getPreco());old.setQuantidade(p.getQuantidade());if(p.getCategoria()!=null&&p.getCategoria().getId()!=null)categorias.findById(p.getCategoria().getId()).ifPresent(old::setCategoria);else old.setCategoria(null);return ResponseEntity.ok(produtos.save(old));}).orElse(ResponseEntity.notFound().build());}
 @DeleteMapping("/{id}") public ResponseEntity<Void> excluir(@PathVariable Long id){if(!produtos.existsById(id))return ResponseEntity.notFound().build();produtos.deleteById(id);return ResponseEntity.noContent().build();}
}
