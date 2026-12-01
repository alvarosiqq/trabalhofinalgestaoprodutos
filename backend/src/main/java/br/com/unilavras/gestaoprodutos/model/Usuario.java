package br.com.unilavras.gestaoprodutos.model;
import jakarta.persistence.*;
@Entity @Table(name="usuarios", uniqueConstraints=@UniqueConstraint(columnNames="email"))
public class Usuario {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
 private String nome; @Column(nullable=false,unique=true) private String email; @Column(nullable=false) private String senha;
 public Usuario(){} public Long getId(){return id;} public String getNome(){return nome;} public void setNome(String n){nome=n;}
 public String getEmail(){return email;} public void setEmail(String e){email=e;} public String getSenha(){return senha;} public void setSenha(String s){senha=s;}
}
