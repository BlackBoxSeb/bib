package com.esame.biblioteca.service;

import java.util.Comparator;
import java.util.List;

import org.springframework.stereotype.Service;

import com.esame.biblioteca.dto.GenereDTO;
import com.esame.biblioteca.model.Libro;
import com.esame.biblioteca.repository.LibroRepository;

@Service
public class LibroService {
	
	private final LibroRepository repo;
	
	public LibroService(LibroRepository repo) {
		this.repo = repo;
	}
	
	public List<Libro> findAll() {

	    List<Libro> libri = repo.findAll();

	    if (libri.isEmpty()) {
	        throw new RuntimeException("Nessun libri presente nel database.");
	    }

	    return libri;
	}
	
	public Libro save(Libro libro) {

	    if (libro == null) {
	        throw new RuntimeException("Il libro non può essere nullo.");
	    }

	    if (repo.existsByTitoloIgnoreCase(libro.getNome())) {
	        throw new RuntimeException("Esiste già un libro con questo nome.");
	    }

	    if (libro.getPrezzo() == null || libro.getPrezzo() <= 0) {
	        throw new RuntimeException("Il prezzo deve essere maggiore di zero.");
	    }

	    return repo.save(libro);
	}
	 
	public List<Libro> findByGenere(String genere) {

	    if (genere == null || genere.isBlank()) {
	        throw new RuntimeException("La genere è obbligatoria.");
	    }

	    List<Libro> libri = repo.findByGenere(genere);

	    if (libri.isEmpty()) {
	        throw new RuntimeException("Nessun libro trovato per questa genere.");
	    }

	    return libri;
	} 
	
	public List<GenereDTO> findGeneri() {

	    List<String> generi = repo.findGeneri();

	    if (generi.isEmpty()) {
	        throw new RuntimeException("Nessun genere trovata.");
	    }

	    return generi.stream()
	            .map(GenereDTO::new)
	            .toList();
	}
	
	 
	 public Double prezzoMedio() {
	        return repo.findAll()
	                .stream()
	                .mapToDouble(Libro::getPrezzo)
	                .average()
	                .orElse(0.0);
	    }

	    public Libro libroMenoCaro() {
	        return repo.findAll()
	                .stream()
	                .min(Comparator.comparing(Libro::getPrezzo))
	                .orElse(null);
	    }

	    public Libro libroPiuCaro() {
	        return repo.findAll()
	                .stream()
	                .max(Comparator.comparing(Libro::getPrezzo))
	                .orElse(null);
	    }


}
