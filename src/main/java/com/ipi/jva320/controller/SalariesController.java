package com.ipi.jva320.controller;

import java.time.LocalDate;
import java.util.Arrays;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.ModelMap;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import com.ipi.jva320.exception.SalarieException;
import com.ipi.jva320.model.SalarieAideADomicile;
import com.ipi.jva320.service.SalarieAideADomicileService;

import jakarta.persistence.EntityExistsException;

@Controller
@RequestMapping("/salaries")
public class SalariesController {
    @Autowired
    SalarieAideADomicileService salarieAideADomicileService;

    // SalarieAideADomicile salarieAideADomicile;

    @GetMapping("")
    public String salaries(final ModelMap model) {
        model.put("salaries", salarieAideADomicileService.getSalaries());
        return "list";
    }

    @GetMapping("/{id}")
    public String detailSalaries(final ModelMap model, @PathVariable Long id) {
        SalarieAideADomicile salarieAideADomicile = salarieAideADomicileService.getSalarie(id);
        model.put("salarie", salarieAideADomicile);
        return "detail_Salarie";
    }

    @GetMapping("/aide/new")
    public String detailSalaries(final ModelMap model) {
        SalarieAideADomicile salarieAideADomicile = new SalarieAideADomicile();
        model.put("salarie", salarieAideADomicile);
        return "detail_Salarie";
    }

    @PostMapping("/save")
    public String modifierSalarie(SalarieAideADomicile salarieAideADomicile, final ModelMap model) throws EntityExistsException, SalarieException {
        salarieAideADomicileService.creerSalarieAideADomicile(salarieAideADomicile);
        model.put("salarie", salarieAideADomicile);
        return "detail_Salarie";
    }

    @PostMapping("/{id}")
    public String creerSalarie(SalarieAideADomicile salarieAideADomicile, final ModelMap model) throws EntityExistsException, SalarieException {
        salarieAideADomicileService.updateSalarieAideADomicile(salarieAideADomicile);
        model.put("salarie", salarieAideADomicile);
        return "detail_Salarie";
    }

}
