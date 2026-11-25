package com.senai.naruto.entities;


import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.validation.constraints.NotBlank;

@Entity
public class Personagem {

    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;
    @NotBlank
    private String nome;
    private String sexo;
    private String elemento;
    private String jinchuriki;
    private String vila;
    private String kage;
    private String nukenin;

    public Personagem(){}

    public Personagem(String nome, String sexo, String elemento, String jinchuriki, String vila, String kage, String nukenin) {
        this.nome = nome;
        this.sexo = sexo;
        this.elemento = elemento;
        this.jinchuriki = jinchuriki;
        this.vila = vila;
        this.kage = kage;
        this.nukenin = nukenin;
    }

    public Personagem(int id, String nome, String sexo, String elemento, String jinchuriki, String vila, String kage, String nukenin) {
        this.id = id;
        this.nome = nome;
        this.sexo = sexo;
        this.elemento = elemento;
        this.jinchuriki = jinchuriki;
        this.vila = vila;
        this.kage = kage;
        this.nukenin = nukenin;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getSexo() {
        return sexo;
    }

    public void setSexo(String sexo) {
        this.sexo = sexo;
    }

    public String getElemento() {
        return elemento;
    }

    public void setElemento(String elemento) {
        this.elemento = elemento;
    }

    public String getJinchuriki() {
        return jinchuriki;
    }

    public void setJinchuriki(String jinchuriki) {
        this.jinchuriki = jinchuriki;
    }

    public String getVila() {
        return vila;
    }

    public void setVila(String vila) {
        this.vila = vila;
    }

    public String getKage() {
        return kage;
    }

    public void setKage(String kage) {
        this.kage = kage;
    }

    public String getNukenin() {
        return nukenin;
    }

    public void setNukenin(String nukenin) {
        this.nukenin = nukenin;
    }

    @Override
    public String toString() {
        return "Personagem{" +
                "id=" + id +
                ", nome='" + nome + '\'' +
                ", sexo='" + sexo + '\'' +
                ", elemento='" + elemento + '\'' +
                ", jinchuriki='" + jinchuriki + '\'' +
                ", vila='" + vila + '\'' +
                ", kage='" + kage + '\'' +
                ", nukenin='" + nukenin + '\'' +
                '}';
    }
}
