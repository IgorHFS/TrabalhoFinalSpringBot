package com.example.demo.app.domain;

import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import org.hibernate.annotations.CreationTimestamp;
import com.fasterxml.jackson.annotation.JsonProperty; // <-- importa aqui

import java.time.LocalDateTime;

@Entity
public class Cliente {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "Nome não pode ser vazio")
    private String nome;

    @Email(message = "Email inválido")
    private String email;

    @Min(value = 0, message = "Idade deve ser maior ou igual a 0")
    private Integer idade;

    @CreationTimestamp
    @Column(updatable = false) // <-- não deixa atualizar no banco
    @JsonProperty(access = JsonProperty.Access.READ_ONLY) // <-- só leitura no JSON
    private LocalDateTime dataCriacao;

    // Getters e setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public Integer getIdade() { return idade; }
    public void setIdade(Integer idade) { this.idade = idade; }

    public LocalDateTime getDataCriacao() { return dataCriacao; }
}

