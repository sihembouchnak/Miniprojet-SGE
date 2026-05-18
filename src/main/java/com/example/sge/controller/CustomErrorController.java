package com.example.sge.controller;

import jakarta.servlet.http.HttpServletRequest;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;

import org.springframework.web.bind.annotation.ResponseStatus;

import org.springframework.web.servlet.ModelAndView;
import org.springframework.http.HttpStatus;

/**
 * Page d’erreur "marque blanche".
 * Permet de remplacer la whitelabel Spring Boot pour les routes non trouvées.
 */
@Controller
public class CustomErrorController {

    public ModelAndView handleError(HttpServletRequest request, Model model) {
        Object statusObj = request.getAttribute("jakarta.servlet.error.status_code");
        if (statusObj == null) {
            statusObj = request.getAttribute("javax.servlet.error.status_code");
        }

        int statusCode = 500;
        if (statusObj instanceof Integer) {
            statusCode = (Integer) statusObj;
        }

        if (statusCode == 404) {
            model.addAttribute("title", "Page introuvable");
            model.addAttribute("message", "La page demandée n’existe pas.");
            model.addAttribute("status", 404);
            model.addAttribute("backUrl", "/");
            return new ModelAndView("error/404", model.asMap());
        }

        model.addAttribute("title", "Une erreur inattendue");
        model.addAttribute("message", "Une erreur inattendue s’est produite. Veuillez réessayer plus tard.");
        model.addAttribute("status", statusCode);
        model.addAttribute("backUrl", "/");
        return new ModelAndView("error/generic", model.asMap());
    }
}

