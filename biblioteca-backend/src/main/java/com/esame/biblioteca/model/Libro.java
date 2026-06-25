package com.esame.biblioteca.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

@Entity
public class Libro {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	
	@NotBlank(message = "Il titolo non può essere vuoto")
	@Size(min = 2, max = 100, message = "Il titolo deve avere tra 2 e 100 caratteri")
	private String titolo;
	
	@NotBlank(message = "Il genere del libro non può essere vuoto")
	@Size(min = 2, max = 50, message = "Il genere deve avere tra 2 e 50 caratteri")
	private String genere;
	
	@NotNull(message = "Il prezzo del libro non può essere nullo")
	@DecimalMin(value = "0.0", inclusive = false, message = "Il prezzo deve essere maggiore di 0")
	private Double prezzo;
	
	@NotBlank(message = "L'immagine del libro non può essere vuota")
	private String immagine;

	public Libro() {
		super();
	}
	
	public Libro(Long id,
			@NotBlank(message = "Il titolo del libro non può essere vuoto") @Size(min = 2, max = 100, message = "Il titolo del libro deve avere tra 2 e 100 caratteri") String nome,
			@NotBlank(message = "Il genere del libro non può essere vuota") @Size(min = 2, max = 50, message = "Il genere deve avere tra 2 e 50 caratteri") String genere,
			@NotNull(message = "Il prezzo del libro non può essere nullo") @DecimalMin(value = "0.0", inclusive = false, message = "Il prezzo deve essere maggiore di 0") Double prezzo,
			@NotBlank(message = "L'immagine del libro non può essere vuota") String immagine) {
		super();
		this.id = id;
		this.titolo = nome;
		this.genere = genere;
		this.prezzo = prezzo;
		this.immagine = immagine;
	}

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getNome() {
		return titolo;
	}

	public void setNome(String titolo) {
		this.titolo = titolo;
	}

	public String getGenere() {
		return genere;
	}

	public void setGenere(String genere) {
		this.genere = genere;
	}

	public Double getPrezzo() {
		return prezzo;
	}

	public void setPrezzo(Double prezzo) {
		this.prezzo = prezzo;
	}

	public String getImmagine() {
		return immagine;
	}

	public void setImmagine(String immagine) {
		this.immagine = immagine;
	}
	
	
	

}
