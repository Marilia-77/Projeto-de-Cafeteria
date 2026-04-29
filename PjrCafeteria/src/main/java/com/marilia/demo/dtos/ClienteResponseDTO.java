package com.marilia.demo.dtos;
//aqui ele protege, ou seja, vai mostrar umas coisa, proteger os dados sesiveis, o que vai aparecer
public class ClienteResponseDTO {
private Long id;
private String nome;
private String email;
public ClienteResponseDTO(Long id,String nome, String email) {
	this.id = id;
	this.nome = nome;
	this.email = email;
}
public Long getId() {
    return id;
    }
public String getNome() {
	return nome;
}
public void setNome(String nome) {
	this.nome = nome;
}
public String getEmail() {
	return email;
}
public void setEmail(String email) {
	this.email = email;
}

}
