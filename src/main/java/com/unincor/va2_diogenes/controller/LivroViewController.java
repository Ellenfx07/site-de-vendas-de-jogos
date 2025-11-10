package com.unincor.va2_diogenes.controller;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.server.ResponseStatusException;

import com.unincor.va2_diogenes.model.domain.Livro;
import com.unincor.va2_diogenes.model.repository.AutorRepository;
import com.unincor.va2_diogenes.model.repository.LivroRepository;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@Controller
@RequestMapping("/livros")
@RequiredArgsConstructor
public class LivroViewController {

    private final LivroRepository livroRepository;
    private final AutorRepository autorRepository;

    // LISTAR
    @GetMapping
    public String listar(Model model) {
        model.addAttribute("livros", livroRepository.findAll());
        return "listarLivro";
    }

    // EDITAR (GET)
    @GetMapping("/editar/{id}")
    public String editarForm(@PathVariable Long id, Model model) {
        Livro livro = livroRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND));
        model.addAttribute("livro", livro);
        model.addAttribute("autores", autorRepository.findAll()); // combo no form
        return "editarLivro";
    }

    @PostMapping("/editar")
    public String editarSubmit(@Valid @ModelAttribute("livro") Livro livro,
            BindingResult br,
            Model model) {
        if (br.hasErrors()) {
            model.addAttribute("autores", autorRepository.findAll());
            return "editarLivro";
        }

        // Resolve o Autor pelo id selecionado no <select>
        if (livro.getAutor() != null && livro.getAutor().getId() != null) {
            var autor = autorRepository.findById(livro.getAutor().getId())
                    .orElse(null);
            livro.setAutor(autor);
        } else {
            livro.setAutor(null);
        }

        livroRepository.save(livro);
        return "redirect:/livros";
    }
}
