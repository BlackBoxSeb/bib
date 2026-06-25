package com.esame.biblioteca.controller;

import java.util.List;

import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.esame.biblioteca.dto.GenereDTO;
import com.esame.biblioteca.model.Libro;
import com.esame.biblioteca.service.LibroService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/libro")
@CrossOrigin(origins = "http://localhost:4200")
public class LibroController {
	
	private final LibroService service;
	
	public LibroController(LibroService service) {
		this.service = service;
	}
	
	@GetMapping
    public List<Libro> findAll() {
        return service.findAll();
    }

    @GetMapping("/genere/{genere}")
    public List<Libro> findByGenere(@PathVariable String genere) {
        return service.findByGenere(genere);
    }

    @GetMapping("/generi")
    public List<GenereDTO> findGenere() {
        return service.findGeneri();
    }

    @GetMapping("/prezzo-medio")
    public Double prezzoMedio() {
        return service.prezzoMedio();
    }

    @GetMapping("/piu-caro")
    public Libro prodottoPiuCaro() {
        return service.libroPiuCaro();
    }

    @GetMapping("/meno-caro")
    public Libro prodottoMenoCaro() {
        return service.libroMenoCaro();
    }

    @PostMapping
    public Libro save(@Valid @RequestBody Libro libro) {
        return service.save(libro);
    }
}
