package org.pedroarruda.Models;


import jakarta.persistence.*;

import java.util.UUID;

@Entity
@Table(name = "publicador")
public class Publicador {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    @Column(columnDefinition = "uuid")
    private UUID id;
    private String nome;
    @Column(unique = true)
    private String email;
    private String telefone;
    private String password;
    private String endereco;
    @Column(nullable = true)
    private boolean isPioneiro = false;
    @Column(nullable = true)
    private boolean isAnciao = false;
    @Column(nullable = true)
    private boolean status = false;
    private Integer numeroCongregacao;


    @ElementCollection
    private String[] roles;

    public UUID getId() {
        return id;
    }

    public void setId(UUID id) {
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

    public String getTelefone() {
        return telefone;
    }

    public void setTelefone(String telefone) {
        this.telefone = telefone;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getEndereco() {
        return endereco;
    }

    public void setEndereco(String endereco) {
        this.endereco = endereco;
    }

    public boolean isPioneiro() {
        return isPioneiro;
    }

    public void setPioneiro(boolean pioneiro) {
        isPioneiro = pioneiro;
    }

    public boolean isAnciao() {
        return isAnciao;
    }

    public void setAnciao(boolean anciao) {
        isAnciao = anciao;
    }

    public boolean isStatus() {
        return status;
    }

    public void setStatus(boolean status) {
        this.status = status;
    }

    public Integer getNumeroCongregacao() {
        return numeroCongregacao;
    }

    public void setNumeroCongregacao(Integer numeroCongregacao) {
        this.numeroCongregacao = numeroCongregacao;
    }

    public String[] getRoles() {
        return roles;
    }

    public void setRoles(String[] roles) {
        this.roles = roles;
    }
}
