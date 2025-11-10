package com.unincor.va2_diogenes.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import com.unincor.va2_diogenes.model.repository.EmprestimoRepository;

@Controller
@RequestMapping("/emprestimos")
@RequiredArgsConstructor
public class EmprestimoViewController {

    private final EmprestimoRepository emprestimoRepository;

    // LISTAR
    @GetMapping
    public String listar(Model model) {
        model.addAttribute("emprestimos", emprestimoRepository.findAll());
        return "listarEmprestimo";
    }
}
