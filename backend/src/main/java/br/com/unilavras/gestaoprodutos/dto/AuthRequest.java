package br.com.unilavras.gestaoprodutos.dto;
import jakarta.validation.constraints.*;
public class AuthRequest { @Email @NotBlank private String email; @NotBlank private String senha; public String getEmail(){return email;} public void setEmail(String e){email=e;} public String getSenha(){return senha;} public void setSenha(String s){senha=s;} }
