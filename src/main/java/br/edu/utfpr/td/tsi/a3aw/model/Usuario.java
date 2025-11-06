package br.edu.utfpr.td.tsi.a3aw.model;

import java.time.LocalDate;
import jakarta.xml.bind.annotation.XmlRootElement;

@XmlRootElement
public class Usuario {
	private String id;
	private String nome;
	private String email;
	private LocalDate dataNascimento;

	public String getId() {
		return id;
	}
	public void setId(String id) {
		this.id = id;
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

	public LocalDate getDataNascimento() {
		return dataNascimento;
	}
	public void setDataNascimento(LocalDate dataNascimento) {
		this.dataNascimento = dataNascimento;
	}
}

