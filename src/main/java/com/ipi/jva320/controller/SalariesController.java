package com.ipi.jva320.controller;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Sort;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Controller;
import org.springframework.ui.ModelMap;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.ipi.jva320.exception.SalarieException;
import com.ipi.jva320.model.SalarieAideADomicile;
import com.ipi.jva320.service.SalarieAideADomicileService;

import jakarta.persistence.EntityExistsException;

@Controller
@RequestMapping("/salaries")
public class SalariesController {
    @Autowired
    SalarieAideADomicileService salarieAideADomicileService;

    @GetMapping("")
    public String salaries(
            final ModelMap model,
            @RequestParam("nom") Optional<String> nom,
            @RequestParam(value = "page", defaultValue = "0") Integer page,
            @RequestParam(value = "size", defaultValue = "10") Integer size,
            @RequestParam(value = "sortDirection", defaultValue = "ASC") String sortDirection,
            @RequestParam(value = "sortProperty", defaultValue = "nom") String sortProperty) {
        Sort sort = Sort.by(Sort.Direction.fromString(sortDirection), sortProperty);
        Pageable pageable = PageRequest.of(page, size, sort);

        if (!nom.isPresent() || nom.get().isBlank()) {
            Page<SalarieAideADomicile> pageSalaries = salarieAideADomicileService.getSalaries(pageable);
            model.put("salaries", pageSalaries);
            model.put("page", page);
            model.put("size", size);
            model.put("sortDirection", sortDirection);
            model.put("sortProperty", sortProperty);
        } else {
            model.put("salaries", salarieAideADomicileService.getSalaries(nom.get(), pageable));
            model.put("page", 0);
            model.put("size", 10);
            model.put("sortDirection", "ASC");
            model.put("sortProperty", "nom");
        }
        model.put("nb_salaries", salarieAideADomicileService.countSalaries());
        return "list";
    }

    @GetMapping("/{id}")
    public String detailSalaries(final ModelMap model, @PathVariable Long id) {
        SalarieAideADomicile salarieAideADomicile = salarieAideADomicileService.getSalarie(id);
        if (salarieAideADomicile == null) { // Gère le cas où le salarié n'existe pas dans la base de données
            return "redirect:/";
        }
        model.put("salarie", salarieAideADomicile);
        model.put("nb_salaries", salarieAideADomicileService.countSalaries());
        return "detail_Salarie";
    }

    @GetMapping("/aide/new")
    public String detailSalaries(final ModelMap model) {
        SalarieAideADomicile salarieAideADomicile = new SalarieAideADomicile();
        model.put("salarie", salarieAideADomicile);
        model.put("nb_salaries", salarieAideADomicileService.countSalaries());
        return "detail_Salarie";
    }

    @PostMapping("/save")
    public String creerSalarie(SalarieAideADomicile salarieAideADomicile, final ModelMap model) throws EntityExistsException, SalarieException {
        salarieAideADomicileService.creerSalarieAideADomicile(salarieAideADomicile);
        model.put("salarie", salarieAideADomicile);
        model.put("nb_salaries", salarieAideADomicileService.countSalaries());
        return "redirect:/salaries";
    }

    @PostMapping("/{id}")
    public String modifierSalarie(SalarieAideADomicile salarieAideADomicile, final ModelMap model) throws EntityExistsException, SalarieException {
        salarieAideADomicileService.updateSalarieAideADomicile(salarieAideADomicile);
        model.put("salarie", salarieAideADomicile);
        model.put("nb_salaries", salarieAideADomicileService.countSalaries());
        return "redirect:/salaries";
    }

    @GetMapping("/{id}/delete")
    public String supprimerSalarie(@PathVariable Long id) throws EntityExistsException, SalarieException {
        salarieAideADomicileService.deleteSalarieAideADomicile(id);
        return "redirect:/salaries";
    }

}
