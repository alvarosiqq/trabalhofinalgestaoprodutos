package br.com.unilavras.gestaoprodutos.model;
import jakarta.persistence.*; import jakarta.validation.constraints.*;
import java.math.BigDecimal;
@Entity @Table(name="produtos")
public class Produto {
  @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
  @NotBlank private String nome;
  private String descricao;
  @NotNull @DecimalMin("0.00") @Column(precision=12,scale=2) private BigDecimal preco;
  @NotNull @Min(0) private Integer quantidade;
  @ManyToOne(fetch=FetchType.EAGER) @JoinColumn(name="categoria_id") private Categoria categoria;
  public Produto() {}
  public Long getId(){return id;} public String getNome(){return nome;} public void setNome(String nome){this.nome=nome;}
  public String getDescricao(){return descricao;} public void setDescricao(String descricao){this.descricao=descricao;}
  public BigDecimal getPreco(){return preco;} public void setPreco(BigDecimal preco){this.preco=preco;}
  public Integer getQuantidade(){return quantidade;} public void setQuantidade(Integer quantidade){this.quantidade=quantidade;}
  public Categoria getCategoria(){return categoria;} public void setCategoria(Categoria categoria){this.categoria=categoria;}
}
