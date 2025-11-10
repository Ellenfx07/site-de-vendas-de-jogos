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

import com.unincor.va2_diogenes.model.domain.Autor;
import com.unincor.va2_diogenes.model.repository.AutorRepository;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@Controller
@RequestMapping("/autores")
@RequiredArgsConstructor
public class AutorViewController {

    private final AutorRepository autorRepository;

    // LISTAR
    @GetMapping
    public String listar(Model model) {
        model.addAttribute("autores", autorRepository.findAll());
        return "listarAutor";
    }

    // EDITAR (GET)
    @GetMapping("/editar/{id}")
    public String editarForm(@PathVariable Long id, Model model) {
        Autor autor = autorRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND));
        model.addAttribute("autor", autor);
        return "editarAutor";
    }

    // EDITAR (POST) - atualizar
    @PostMapping("/editar")
    public String editarSubmit(@Valid @ModelAttribute("autor") Autor autor,
                               BindingResult bindingResult) {
        if (bindingResult.hasErrors()) {
            return "editarAutor";
        }
        // Garante edição (id deve vir do form)
        autorRepository.save(autor);
        return "redirect:/autores";
    }
}
