-- Insérer les filières
INSERT INTO filieres (nom, niveau, capacite) VALUES ('DSI', 'Licence', 30);
INSERT INTO filieres (nom, niveau, capacite) VALUES ('GL', 'Licence', 25);

-- Insérer les utilisateurs
INSERT INTO utilisateurs (username, password, role) VALUES ('admin', '$2a$10$slYQmyNdGzin7olVgsixFOPFxZHxUN8w7w8.pQzJXJqJe7vJN6YwS', 'ADMIN');
INSERT INTO utilisateurs (username, password, role) VALUES ('user1', '$2a$10$slYQmyNdGzin7olVgsixFOPFxZHxUN8w7w8.pQzJXJqJe7vJN6YwS', 'USER');

-- Insérer les modules
INSERT INTO modules (nom, code, coefficient, filiere_id) VALUES ('Algorithmique', 'ALG1', 3, 1);
INSERT INTO modules (nom, code, coefficient, filiere_id) VALUES ('Base de données', 'BDD1', 2, 1);
INSERT INTO modules (nom, code, coefficient, filiere_id) VALUES ('POO Java', 'JAVA1', 3, 1);
INSERT INTO modules (nom, code, coefficient, filiere_id) VALUES ('Réseaux informatiques', 'RESEAU1', 2, 1);
INSERT INTO modules (nom, code, coefficient, filiere_id) VALUES ('Mathématiques discrètes', 'MATH1', 2, 1);

-- Insérer les étudiants
INSERT INTO etudiants (nom, prenom, email, cin, groupe, moyenne, filiere_id) VALUES ('Ben Mohamed', 'Aymen', 'aymen@example.com', 'AB123456', 'DSI2', 0, 1);
INSERT INTO etudiants (nom, prenom, email, cin, groupe, moyenne, filiere_id) VALUES ('Dupont', 'Marie', 'marie@example.com', 'CD789012', 'DSI2', 0, 1);
INSERT INTO etudiants (nom, prenom, email, cin, groupe, moyenne, filiere_id) VALUES ('Martin', 'Jean', 'jean@example.com', 'EF345678', 'DSI1', 0, 1);

-- Insérer les notes
INSERT INTO notes (valeur, etudiant_id, module_id) VALUES (15.50, 1, 1);
INSERT INTO notes (valeur, etudiant_id, module_id) VALUES (13.00, 1, 2);
INSERT INTO notes (valeur, etudiant_id, module_id) VALUES (17.00, 1, 3);
INSERT INTO notes (valeur, etudiant_id, module_id) VALUES (11.50, 1, 4);
INSERT INTO notes (valeur, etudiant_id, module_id) VALUES (14.00, 1, 5);

INSERT INTO notes (valeur, etudiant_id, module_id) VALUES (18.00, 2, 1);
INSERT INTO notes (valeur, etudiant_id, module_id) VALUES (16.50, 2, 2);
INSERT INTO notes (valeur, etudiant_id, module_id) VALUES (19.00, 2, 3);
INSERT INTO notes (valeur, etudiant_id, module_id) VALUES (17.50, 2, 4);
INSERT INTO notes (valeur, etudiant_id, module_id) VALUES (18.50, 2, 5);

INSERT INTO notes (valeur, etudiant_id, module_id) VALUES (9.00, 3, 1);
INSERT INTO notes (valeur, etudiant_id, module_id) VALUES (8.50, 3, 2);
INSERT INTO notes (valeur, etudiant_id, module_id) VALUES (10.00, 3, 3);
INSERT INTO notes (valeur, etudiant_id, module_id) VALUES (7.50, 3, 4);
INSERT INTO notes (valeur, etudiant_id, module_id) VALUES (9.50, 3, 5);
