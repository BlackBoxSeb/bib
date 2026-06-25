package com.esame.biblioteca.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.esame.biblioteca.model.Libro;

public interface LibroRepository extends JpaRepository<Libro, Long> {
	
	List<Libro> findByGenere(String genere);
	
	  @Query("SELECT DISTINCT l.genere FROM Libro l")
	    List<String> findGeneri();
	  
	  boolean existsByTitoloIgnoreCase(String titolo);

}
