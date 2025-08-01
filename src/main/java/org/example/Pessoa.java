package org.example;

public class Pessoa {

  private Long id;
  private String nome;
  private String cpf;

  public Pessoa() {
  }

  public Pessoa(Long id, String nome, String cpf) {
    this.id = id;
    this.nome = nome;
    this.cpf = cpf;
  }

  public Pessoa(String nome){
    this.nome = nome;
  }

  public Long getId() {
    return id;
  }

  public void setId(Long id) {
    this.id = id;
  }

  public String getNome() {
    return nome;
  }

  public void setNome(String nome) {
    this.nome = nome;
  }

  public String getCpf() {
    return cpf;
  }

  public void setCpf(String email) {
    this.cpf = email;
  }
}
