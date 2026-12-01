package br.com.unilavras.gestaoprodutos.dto;
import jakarta.validation.constraints.*;
public class RegisterRequest { @NotBlank private String nome; @Email @NotBlank private String email; @Size(min=6) private String senha; public String getNome(){return nome;} public void setNome(String n){nome=n;} public String getEmail(){return email;} public void setEmail(String e){email=e;} public String getSenha(){return senha;} public void setSenha(String s){senha=s;} }
