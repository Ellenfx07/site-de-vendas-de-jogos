package com.unincor.va2_diogenes.model.domain;

import jakarta.persistence.*;
import jakarta.validation.constraints.FutureOrPresent;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;

@Entity
@Table(name = "emprestimos")
@Getter @Setter
public class Emprestimo {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotNull
    @Column(nullable = false)
    private LocalDate dataEmprestimo;

    @FutureOrPresent
    @Column(nullable = false)
    private LocalDate dataPrevistaDevolucao;

    // N:1 com Livro (lado "muitos")
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "livro_id", nullable = false,
            foreignKey = @ForeignKey(name = "fk_emprestimo_livro"))
    private Livro livro;
}
