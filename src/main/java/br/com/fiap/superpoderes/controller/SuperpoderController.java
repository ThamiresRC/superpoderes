package br.com.fiap.superpoderes.controller;

import br.com.fiap.superpoderes.repository.SuperpoderRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class SuperpoderController {

    @Autowired
    SuperpoderRepository repository;

    @GetMapping("/")
    public String index(Model model) {
        model.addAttribute("poderes", repository.findAllByOrderByNivelInutilidadeDesc());
        return "index";
    }
}
