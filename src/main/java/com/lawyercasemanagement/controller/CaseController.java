package com.lawyercasemanagement.controller;

import com.lawyercasemanagement.model.CaseForm;
import com.lawyercasemanagement.model.CaseStatus;
import com.lawyercasemanagement.service.CaseService;
import com.lawyercasemanagement.service.ClientService;
import com.lawyercasemanagement.service.LawyerService;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/cases")
public class CaseController {

    private final CaseService caseService;
    private final LawyerService lawyerService;
    private final ClientService clientService;

    public CaseController(CaseService caseService, LawyerService lawyerService, ClientService clientService) {
        this.caseService = caseService;
        this.lawyerService = lawyerService;
        this.clientService = clientService;
    }

    @GetMapping
    public String listCases(Model model) {
        model.addAttribute("cases", caseService.findAllCases());
        return "cases/list";
    }

    @GetMapping("/{id}")
    public String viewCase(@PathVariable Long id, Model model) {
        model.addAttribute("caseItem", caseService.getCaseById(id));
        return "cases/detail";
    }

    @GetMapping("/new")
    public String showCreateForm(Model model) {
        populateFormModel(model);
        model.addAttribute("caseForm", new CaseForm());
        return "cases/form";
    }

    @PostMapping
    public String createCase(@Valid @ModelAttribute("caseForm") CaseForm caseForm, BindingResult bindingResult, Model model) {
        if (bindingResult.hasErrors()) {
            populateFormModel(model);
            return "cases/form";
        }

        caseService.createCase(caseForm);
        return "redirect:/cases";
    }

    private void populateFormModel(Model model) {
        model.addAttribute("lawyers", lawyerService.findAllLawyers());
        model.addAttribute("clients", clientService.findAllClients());
        model.addAttribute("statuses", CaseStatus.values());
    }
}
