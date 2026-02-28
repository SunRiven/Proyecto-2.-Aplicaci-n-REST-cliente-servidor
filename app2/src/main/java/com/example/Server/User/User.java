package com.example.Server.User;

import com.example.Server.CocheTrabajo.CocheTrabajo;
import com.example.Server.OrdenadorTrabajo.OrdenadorTrabajo;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToOne;

@Entity
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Integer id;

    private String name;
    private String email;

    @OneToOne
    private CocheTrabajo coche;

    @OneToOne
    private OrdenadorTrabajo ordenador;

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public CocheTrabajo getCoche() {
        return coche;
    }

    public void setCoche(CocheTrabajo coche) {
        this.coche = coche;
    }

    public OrdenadorTrabajo getOrdenador() {
        return ordenador;
    }

    public void setOrdenador(OrdenadorTrabajo ordenador) {
        this.ordenador = ordenador;
    }
}
