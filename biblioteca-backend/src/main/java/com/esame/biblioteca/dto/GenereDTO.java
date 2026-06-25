package com.esame.biblioteca.dto;

public class GenereDTO {

	private String titolo;

    public GenereDTO() {
    }

    public GenereDTO(String titolo) {
        this.titolo = titolo;
    }

    public String getTitolo() {
        return titolo;
    }

    public void setTitolo(String titolo) {
        this.titolo = titolo;
    }
}
