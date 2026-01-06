package com.nm068.workshop.entities;

import java.io.Serializable;
import java.util.Objects;

import com.fasterxml.jackson.annotation.JsonIgnore;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

import lombok.Getter;
import lombok.Setter;

@Getter // gera getters automaticamente
@Entity // diz ao JPA que isso é uma entidade (tabela)
@Table(name = "tb_user") // nome da tabela no banco
public class User implements Serializable {

    private static final long serialVersionUID = 1L;

    @Id // chave primária
    @GeneratedValue(strategy = GenerationType.IDENTITY) // auto incremento no banco
    private Long id;

    @Setter private String name;

    @Setter private String email;

    @Setter private String phone;

    @JsonIgnore // NÃO aparece no JSON da API
    @Setter
    private String password;

    // construtor vazio (obrigatório para o JPA)
    public User() {
    }

    // construtor com parâmetros
    public User(Long id, String name, String email, String phone, String password) {
        this.id = id;
        this.name = name;
        this.email = email;
        this.phone = phone;
        this.password = password;
    }

    // usado internamente pelo Java (HashMap, Set, etc.)
    @Override
    public int hashCode() {
        return Objects.hash(id);
    }

    // compara objetos User pelo id
    @Override
    public boolean equals(Object obj) {
        if (this == obj)
            return true;
        if (obj == null)
            return false;
        if (getClass() != obj.getClass())
            return false;
        User other = (User) obj;
        return Objects.equals(id, other.id);
    }
}
