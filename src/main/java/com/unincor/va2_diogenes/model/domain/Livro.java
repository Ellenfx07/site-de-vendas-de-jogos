package com.unincor.va2_diogenes.model.domain;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(
    name = "livros",
    uniqueConstraints = {
        @UniqueConstraint(name = "uk_livro_isbn", columnNames = "isbn")
    }
)
@Getter @Setter
public class Livro {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotNull
    @Column(nullable = false, length = 200)
    private String titulo;

    // Único na base
    @Column(nullable = false, length = 20, unique = true)
    private String isbn;

    private Integer anoPublicacao;

    // N:1 com Autor (lado "muitos")
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "autor_id", nullable = false,
            foreignKey = @ForeignKey(name = "fk_livro_autor"))
    private Autor autor;

    // 1:N com Empréstimo (lado "um")
    @OneToMany(
            mappedBy = "livro",
            cascade = CascadeType.ALL,
            orphanRemoval = true
    )
    private List<Emprestimo> emprestimos = new ArrayList<>();
}
