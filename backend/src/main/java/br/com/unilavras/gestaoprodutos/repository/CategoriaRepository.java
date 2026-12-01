package br.com.unilavras.gestaoprodutos.repository;
import br.com.unilavras.gestaoprodutos.model.Categoria; import org.springframework.data.jpa.repository.JpaRepository;
public interface CategoriaRepository extends JpaRepository<Categoria,Long> {}
