package com.example.sge.controller;

import com.example.sge.dto.BulletinDTO;
import com.example.sge.model.Etudiant;
import com.example.sge.service.EtudiantService;
import com.example.sge.service.NoteService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/bulletins")
public class BulletinController {

    @Autowired
    private EtudiantService etudiantService;

    @Autowired
    private NoteService noteService;

    @GetMapping
    public String liste(Model model) {
        List<BulletinDTO> bulletins = etudiantService.listerTous().stream()
                .map(noteService::construireBulletin)
                .toList();
        model.addAttribute("bulletins", bulletins);
        return "bulletins/liste";
    }

    @GetMapping("/{etudiantId}")
    public String detail(@PathVariable Long etudiantId, Model model) {
        Etudiant etudiant = etudiantService.trouverParId(etudiantId)
                .orElseThrow(() -> new RuntimeException(
                        "Étudiant introuvable : " + etudiantId));
        BulletinDTO bulletin = noteService.construireBulletin(etudiant);
        model.addAttribute("bulletin", bulletin);
        model.addAttribute("totalCoefficients",
                bulletin.getNotes().stream()
                        .mapToInt(note -> note.getModule().getCoefficient())
                        .sum());
        model.addAttribute("totalSomme",
                bulletin.getNotes().stream()
                        .mapToDouble(note -> note.getValeur()
                                * note.getModule().getCoefficient())
                        .sum());
        return "bulletins/detail";
    }
}
