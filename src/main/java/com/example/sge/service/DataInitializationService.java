package com.example.sge.service;

import com.example.sge.model.Etudiant;
import com.example.sge.model.Filiere;
import com.example.sge.model.Module;
import com.example.sge.model.Note;
import com.example.sge.model.Role;
import com.example.sge.model.Utilisateur;
import com.example.sge.repository.*;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class DataInitializationService implements CommandLineRunner {

    private final FiliereRepository filiereRepository;
    private final UtilisateurRepository utilisateurRepository;
    private final ModuleRepository moduleRepository;
    private final EtudiantRepository etudiantRepository;
    private final NoteRepository noteRepository;
    private final PasswordEncoder passwordEncoder;

    public DataInitializationService(FiliereRepository filiereRepository,
                                     UtilisateurRepository utilisateurRepository,
                                     ModuleRepository moduleRepository,
                                     EtudiantRepository etudiantRepository,
                                     NoteRepository noteRepository,
                                     PasswordEncoder passwordEncoder) {
        this.filiereRepository = filiereRepository;
        this.utilisateurRepository = utilisateurRepository;
        this.moduleRepository = moduleRepository;
        this.etudiantRepository = etudiantRepository;
        this.noteRepository = noteRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    public void run(String... args) throws Exception {
        // Check if data already exists
        if (filiereRepository.count() > 0) {
            return;
        }

        // Insert filieres
        Filiere dsi = new Filiere(null, "DSI", "Licence", 30);
        Filiere gl = new Filiere(null, "GL", "Licence", 25);
        filiereRepository.save(dsi);
        filiereRepository.save(gl);

        // Insert utilisateurs
        Utilisateur admin = new Utilisateur();
        admin.setUsername("admin");
        admin.setPassword(passwordEncoder.encode("admin123"));
        admin.setRole(Role.ADMIN);
        utilisateurRepository.save(admin);

        Utilisateur user1 = new Utilisateur();
        user1.setUsername("user1");
        user1.setPassword(passwordEncoder.encode("user123"));
        user1.setRole(Role.USER);
        utilisateurRepository.save(user1);

        // Insert modules
        Module alg = new Module();
        alg.setNom("Algorithmique");
        alg.setCode("ALG1");
        alg.setCoefficient(3);
        alg.setFiliere(dsi);
        moduleRepository.save(alg);

        Module bdd = new Module();
        bdd.setNom("Base de données");
        bdd.setCode("BDD1");
        bdd.setCoefficient(2);
        bdd.setFiliere(dsi);
        moduleRepository.save(bdd);

        Module java = new Module();
        java.setNom("POO Java");
        java.setCode("JAVA1");
        java.setCoefficient(3);
        java.setFiliere(dsi);
        moduleRepository.save(java);

        Module reseau = new Module();
        reseau.setNom("Réseaux informatiques");
        reseau.setCode("RESEAU1");
        reseau.setCoefficient(2);
        reseau.setFiliere(dsi);
        moduleRepository.save(reseau);

        Module math = new Module();
        math.setNom("Mathématiques discrètes");
        math.setCode("MATH1");
        math.setCoefficient(2);
        math.setFiliere(dsi);
        moduleRepository.save(math);

        // Insert etudiants
        Etudiant etudiant1 = new Etudiant();
        etudiant1.setNom("Ben Mohamed");
        etudiant1.setPrenom("Aymen");
        etudiant1.setEmail("aymen@example.com");
        etudiant1.setCin("AB123456");
        etudiant1.setGroupe("DSI2");
        etudiant1.setMoyenne(0);
        etudiant1.setFiliere(dsi);
        etudiantRepository.save(etudiant1);

        Etudiant etudiant2 = new Etudiant();
        etudiant2.setNom("Dupont");
        etudiant2.setPrenom("Marie");
        etudiant2.setEmail("marie@example.com");
        etudiant2.setCin("CD789012");
        etudiant2.setGroupe("DSI2");
        etudiant2.setMoyenne(0);
        etudiant2.setFiliere(dsi);
        etudiantRepository.save(etudiant2);

        Etudiant etudiant3 = new Etudiant();
        etudiant3.setNom("Martin");
        etudiant3.setPrenom("Jean");
        etudiant3.setEmail("jean@example.com");
        etudiant3.setCin("EF345678");
        etudiant3.setGroupe("DSI1");
        etudiant3.setMoyenne(0);
        etudiant3.setFiliere(dsi);
        etudiantRepository.save(etudiant3);

        // Insert notes
        Note note1 = new Note();
        note1.setValeur(15.50);
        note1.setEtudiant(etudiant1);
        note1.setModule(alg);
        noteRepository.save(note1);

        Note note2 = new Note();
        note2.setValeur(13.00);
        note2.setEtudiant(etudiant1);
        note2.setModule(bdd);
        noteRepository.save(note2);

        Note note3 = new Note();
        note3.setValeur(17.00);
        note3.setEtudiant(etudiant1);
        note3.setModule(java);
        noteRepository.save(note3);

        Note note4 = new Note();
        note4.setValeur(11.50);
        note4.setEtudiant(etudiant1);
        note4.setModule(reseau);
        noteRepository.save(note4);

        Note note5 = new Note();
        note5.setValeur(14.00);
        note5.setEtudiant(etudiant1);
        note5.setModule(math);
        noteRepository.save(note5);

        Note note6 = new Note();
        note6.setValeur(18.00);
        note6.setEtudiant(etudiant2);
        note6.setModule(alg);
        noteRepository.save(note6);

        Note note7 = new Note();
        note7.setValeur(16.50);
        note7.setEtudiant(etudiant2);
        note7.setModule(bdd);
        noteRepository.save(note7);

        Note note8 = new Note();
        note8.setValeur(19.00);
        note8.setEtudiant(etudiant2);
        note8.setModule(java);
        noteRepository.save(note8);

        Note note9 = new Note();
        note9.setValeur(17.50);
        note9.setEtudiant(etudiant2);
        note9.setModule(reseau);
        noteRepository.save(note9);

        Note note10 = new Note();
        note10.setValeur(18.50);
        note10.setEtudiant(etudiant2);
        note10.setModule(math);
        noteRepository.save(note10);

        Note note11 = new Note();
        note11.setValeur(9.00);
        note11.setEtudiant(etudiant3);
        note11.setModule(alg);
        noteRepository.save(note11);

        Note note12 = new Note();
        note12.setValeur(8.50);
        note12.setEtudiant(etudiant3);
        note12.setModule(bdd);
        noteRepository.save(note12);

        Note note13 = new Note();
        note13.setValeur(10.00);
        note13.setEtudiant(etudiant3);
        note13.setModule(java);
        noteRepository.save(note13);

        Note note14 = new Note();
        note14.setValeur(7.50);
        note14.setEtudiant(etudiant3);
        note14.setModule(reseau);
        noteRepository.save(note14);

        Note note15 = new Note();
        note15.setValeur(9.50);
        note15.setEtudiant(etudiant3);
        note15.setModule(math);
        noteRepository.save(note15);

        System.out.println("✓ Database initialized with default data");
    }
}
