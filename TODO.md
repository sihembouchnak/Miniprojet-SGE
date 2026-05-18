# TODO

- [ ] (1) Comprendre la cause du /error whitelabel (recherche côté code)
- [x] (2) Identifier qu’il n’existe pas de mapping explicite pour `/error`
- [x] (3) Mettre à jour `application.properties` pour désactiver la whitelabel (`server.error.whitelabel.enabled=false`)
- [x] (4) Ajouter un contrôleur `CustomErrorController` qui mappe `/error` et renvoie une vue Thymeleaf (404 + page générique)
- [x] (5) Créer les templates Thymeleaf : `templates/error/404.html` et `templates/error/generic.html`

- [ ] (6) Lancer l’app et tester une URL inexistante pour valider le rendu

