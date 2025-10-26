package com.smartclinic.controller;

import com.smartclinic.dto.*;
import com.smartclinic.model.Insumo;
import com.smartclinic.service.InsumoService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;
import java.net.URI;
import java.util.List;
import org.springframework.ui.Model;

@Controller
@RequestMapping("/insumos")
public class InsumoController {

    private final InsumoService service;

    public InsumoController(InsumoService service) {
        this.service = service;
    }


    // --------------------- TELAS THYMELEAF ---------------------

    @GetMapping("/cadastro")
    public String telaCadastro(Model model) {
        model.addAttribute("insumo", new Insumo());
        return "insumos/cadastro";
    }

    @GetMapping("/consulta")
    public String telaConsulta(Model model) {
        model.addAttribute("insumos", service.findAll());
        return "insumos/consulta";
    }

    @GetMapping("/relatorios")
    public String telaRelatorios() {
        return "insumos/relatorios";
    }


    // --------------------- CRUD ---------------------

    @PostMapping("/salvar")
    public String salvar(@ModelAttribute Insumo insumo) {
        // Garante que JPA vai gerar o ID automaticamente
        insumo.setId(null);

        if (insumo.getId() != null) {
            // Atualização (Update)
            InsumoUpdateDTO dto = new InsumoUpdateDTO(
                    insumo.getNome(),
                    insumo.getQuantidade(),
                    insumo.getQuantidadeMinima(),
                    insumo.getDataValidade(),
                    insumo.getCategoria(),
                    insumo.getFornecedor()
            );
            service.update(insumo.getId(), dto);
        } else {
            // Criação (Create)
            InsumoCreateDTO dto = new InsumoCreateDTO(
                    insumo.getNome(),
                    insumo.getQuantidade(),
                    insumo.getQuantidadeMinima(),
                    insumo.getDataValidade(),
                    insumo.getCategoria(),
                    insumo.getFornecedor()
            );
            service.create(dto);
        }

        return "redirect:/insumos/consulta";
    }


    // Tela de edição de insumo
    @GetMapping("/editar/{id}")
    public String telaEditar(@PathVariable Long id, Model model) {
        Insumo insumo = service.findById(id);
        model.addAttribute("insumo", insumo);
        return "insumos/cadastro";
    }

    // Deletar insumo
    @GetMapping("/deletar/{id}")
    public String deletar(@PathVariable Long id) {
        service.delete(id);
        return "redirect:/insumos/consulta";
    }

    // Retornar todos os insumos em JSON
    @GetMapping("/api")
    @ResponseBody
    public List<Insumo> listar() {
        return service.getAll();
    }

    // Retornar um insumo por ID em JSON
    @GetMapping("/api/{id}")
    @ResponseBody
    public Insumo buscarPorId(@PathVariable Long id) {
        return service.findById(id);
    }

}
