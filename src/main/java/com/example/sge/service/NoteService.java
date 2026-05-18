package com.example.sge.service;

import com.example.sge.dto.BulletinDTO;
import com.example.sge.model.Etudiant;
import com.example.sge.model.Module;
import com.example.sge.model.Note;
import com.example.sge.repository.EtudiantRepository;
import com.example.sge.repository.ModuleRepository;
import com.example.sge.repository.NoteRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class NoteService {

    @Autowired
    private NoteRepository noteRepository;

    @Autowired
    private EtudiantRepository etudiantRepository;

    @Autowired
    private ModuleRepository moduleRepository;

    public Note ajouterNote(Note note) {
        validerValeur(note.getValeur());
        Etudiant etudiant = chargerEtudiant(note.getEtudiant());
        Module module = chargerModule(note.getModule());
        note.setEtudiant(etudiant);
        note.setModule(module);
        Note saved = noteRepository.save(note);
        mettreAJourMoyenne(etudiant.getId());
        return saved;
    }

    public List<Note> listerParEtudiant(Long etudiantId) {
        return noteRepository.findByEtudiantId(etudiantId);
    }

    public List<Note> listerParModule(Long moduleId) {
        return noteRepository.findByModuleId(moduleId);
    }

    public Double calculerMoyenne(Long etudiantId) {
        Double moyenne = noteRepository.calculerMoyenne(etudiantId);
        return moyenne == null ? 0.0 : moyenne;
    }

    public void mettreAJourMoyenne(Long etudiantId) {
        Etudiant etudiant = etudiantRepository.findById(etudiantId)
                .orElseThrow(() -> new RuntimeException(
                        "Etudiant introuvable : " + etudiantId));
        Double moyenne = calculerMoyenne(etudiantId);
        etudiant.setMoyenne(Math.round(moyenne * 100.0) / 100.0);
        etudiantRepository.save(etudiant);
    }

    public Note modifier(Long id, Note note) {
        validerValeur(note.getValeur());
        Note existing = noteRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Note introuvable : " + id));
        existing.setValeur(note.getValeur());
        if (note.getModule() != null && note.getModule().getId() != null) {
            existing.setModule(chargerModule(note.getModule()));
        }
        if (note.getEtudiant() != null && note.getEtudiant().getId() != null) {
            existing.setEtudiant(chargerEtudiant(note.getEtudiant()));
        }
        Note saved = noteRepository.save(existing);
        mettreAJourMoyenne(saved.getEtudiant().getId());
        return saved;
    }

    public void supprimer(Long id) {
        Note existing = noteRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Note introuvable : " + id));
        Long etudiantId = existing.getEtudiant().getId();
        noteRepository.deleteById(id);
        mettreAJourMoyenne(etudiantId);
    }

    public BulletinDTO construireBulletin(Etudiant etudiant) {
        List<Note> notes = listerParEtudiant(etudiant.getId());
        double moyenne = calculerMoyenne(etudiant.getId());
        String mention = calculerMention(moyenne);
        boolean admis = moyenne >= 10.0;
        return new BulletinDTO(etudiant, notes, Math.round(moyenne * 100.0) / 100.0, mention, admis);
    }

    private void validerValeur(double valeur) {
        if (valeur < 0 || valeur > 20) {
            throw new IllegalArgumentException("La valeur de la note doit être comprise entre 0 et 20.");
        }
    }

    private Etudiant chargerEtudiant(Etudiant etudiant) {
        if (etudiant == null || etudiant.getId() == null) {
            throw new IllegalArgumentException("L'etudiant doit être précisé avec un id.");
        }
        return etudiantRepository.findById(etudiant.getId())
                .orElseThrow(() -> new RuntimeException(
                        "Etudiant introuvable : " + etudiant.getId()));
    }

    private Module chargerModule(Module module) {
        if (module == null || module.getId() == null) {
            throw new IllegalArgumentException("Le module doit être précisé avec un id.");
        }
        return moduleRepository.findById(module.getId())
                .orElseThrow(() -> new RuntimeException(
                        "Module introuvable : " + module.getId()));
    }

    private String calculerMention(double moyenne) {
        if (moyenne >= 16) {
            return "Excellent";
        }
        if (moyenne >= 14) {
            return "Très bien";
        }
        if (moyenne >= 12) {
            return "Bien";
        }
        if (moyenne >= 10) {
            return "Passable";
        }
        return "Ajourné";
    }
}
