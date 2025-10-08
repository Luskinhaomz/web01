package com.ifsp.web.controller;

import com.ifsp.web.model.Produto;
import com.ifsp.web.repository.ProdutoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/produtos")
public class ProdutoController {

    @Autowired
    private ProdutoRepository produtoRepository;

    @GetMapping
public String listarProdutos(Model model) {
    if (produtoRepository.count() == 0) {
        produtoRepository.save(new Produto(null, "Blusa social branca", 99.90, 10));
        produtoRepository.save(new Produto(null, "Sandália", 79.90, 15));
        produtoRepository.save(new Produto(null, "Bolsa", 120.00, 8));
        produtoRepository.save(new Produto(null, "Sapato", 150.00, 12));
        produtoRepository.save(new Produto(null, "Cinto", 49.90, 20));
        produtoRepository.save(new Produto(null, "Blazer feminino", 199.90, 5));
        produtoRepository.save(new Produto(null, "Terno masculino", 399.90, 3));
    }
    model.addAttribute("produtos", produtoRepository.findAll());
    return "produtos";
}

    @GetMapping("/novo")
    public String novoProdutoForm(Model model) {
        model.addAttribute("produto", new Produto(null, "", 0.0, 0));
        return "produto_form";
    }

    @PostMapping("/salvar")
    public String salvarProduto(@ModelAttribute Produto produto) {
        produtoRepository.save(produto);
        return "redirect:/produtos";
    }

    @GetMapping("/editar/{id}")
    public String editarProduto(@PathVariable Long id, Model model) {
        model.addAttribute("produto", produtoRepository.findById(id).orElse(null));
        return "produto_form";
    }

    @GetMapping("/excluir/{id}")
    public String excluirProduto(@PathVariable Long id) {
        produtoRepository.deleteById(id);
        return "redirect:/produtos";
    }
}