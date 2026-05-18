package com.example.sge.controller;

import com.example.sge.model.Etudiant;
import com.example.sge.model.Module;
import com.example.sge.model.Note;
import com.example.sge.repository.ModuleRepository;
import com.example.sge.service.EtudiantService;
import com.example.sge.service.NoteService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/notes")
public class NoteWebController {

    @Autowired
    private EtudiantService etudiantService;

    @Autowired
    private ModuleRepository moduleRepository;

    @Autowired
    private NoteService noteService;

    @GetMapping("/form")
    public String form(Model model) {
        List<Etudiant> etudiants = etudiantService.listerTous();
        List<Module> modules = moduleRepository.findAll();
        model.addAttribute("note", new Note());
        model.addAttribute("etudiants", etudiants);
        model.addAttribute("modules", modules);
        return "notes/form";
    }

    @PostMapping("/form")
    public String submit(@ModelAttribute Note note) {
        noteService.ajouterNote(note);
        return "redirect:/bulletins";
    }
}
