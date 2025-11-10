package com.unincor.va2_diogenes.model.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.unincor.va2_diogenes.model.domain.Autor;

public interface AutorRepository extends JpaRepository<Autor, Long> {

}
