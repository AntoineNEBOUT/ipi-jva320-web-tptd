package com.ipi.jva320.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.ModelMap;
import org.springframework.web.bind.annotation.GetMapping;

import com.ipi.jva320.service.SalarieAideADomicileService;

@Controller
public class HomeController {
    @Autowired
    SalarieAideADomicileService salarieAideADomicileService;

    @GetMapping("/")
    public String home(final ModelMap model) {
        model.put("nb_salaries", salarieAideADomicileService.countSalaries());
        return "home";
    }
    
}
