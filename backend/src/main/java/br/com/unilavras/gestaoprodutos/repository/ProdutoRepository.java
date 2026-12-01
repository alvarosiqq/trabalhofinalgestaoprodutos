package br.com.unilavras.gestaoprodutos.repository;
import br.com.unilavras.gestaoprodutos.model.Produto; import org.springframework.data.jpa.repository.JpaRepository;
public interface ProdutoRepository extends JpaRepository<Produto,Long> {}
