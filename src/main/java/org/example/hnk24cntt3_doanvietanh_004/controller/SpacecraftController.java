package org.example.hnk24cntt3_doanvietanh_004.controller;

import jakarta.validation.Valid;
import org.example.hnk24cntt3_doanvietanh_004.model.entity.Spacecraft;
import org.example.hnk24cntt3_doanvietanh_004.service.SpacecraftService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/spacecraft")
public class SpacecraftController {

    @Autowired
    private SpacecraftService service;

    @GetMapping("")
    public String listSpacecrafts(Model model,
                                  @RequestParam(defaultValue = "0") int page,
                                  @RequestParam(defaultValue = "") String keyword) {
        Pageable pageable = PageRequest.of(page, 5);
        Page<Spacecraft> spacecraftPage = service.getAllWithPaginationAndSearch(keyword, pageable);

        model.addAttribute("pageData", spacecraftPage);
        model.addAttribute("keyword", keyword);
        return "index";
    }

    @GetMapping("/create")
    public String showCreateForm(Model model) {
        model.addAttribute("spacecraft", new Spacecraft());
        return "form";
    }

    @PostMapping("/save")
    public String saveSpacecraft(@Valid @ModelAttribute("spacecraft") Spacecraft spacecraft,
                                 BindingResult result, Model model) {
        if (result.hasErrors()) {
            return "form";
        }
        service.save(spacecraft);
        return "redirect:/spacecraft";
    }

    @GetMapping("/edit/{id}")
    public String showEditForm(@PathVariable Long id, Model model) {
        Spacecraft spacecraft = service.getById(id);
        if (spacecraft == null) {
            return "redirect:/spacecraft";
        }
        model.addAttribute("spacecraft", spacecraft);
        return "form";
    }

    @GetMapping("/delete/{id}")
    public String deleteSpacecraft(@PathVariable Long id) {
        service.deleteById(id);
        return "redirect:/spacecraft";
    }
}