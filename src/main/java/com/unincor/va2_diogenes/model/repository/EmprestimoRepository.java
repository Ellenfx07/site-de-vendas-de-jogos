package com.unincor.va2_diogenes.model.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.unincor.va2_diogenes.model.domain.Emprestimo;

public interface EmprestimoRepository extends JpaRepository<Emprestimo, Long> {

}
