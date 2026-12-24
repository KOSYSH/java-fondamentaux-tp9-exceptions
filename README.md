# TP 9 — Exceptions en Java

Ouvrir le dossier dans IntelliJ IDEA avec un JDK 17 ou ultérieur. Marquer `src` comme **Sources Root**, puis lancer `com.example.tp9.Main` avec le dossier du projet comme répertoire de travail.

## Calculatrice et lecture de fichiers

![Exception arithmétique interceptée, calculs et lecture d’un fichier dans IntelliJ](captures/01-calculatrice-et-lecture.jpg)

L’addition et la division valides renvoient 8 et 5. La division par zéro est refusée. Le programme compare la propagation d’`IOException`, la fermeture dans `finally` et le `try-with-resources`.

## Validation et journal

![Fichier absent, validation des utilisateurs et lignes du journal dans IntelliJ](captures/02-validation-et-journal.jpg)

Alice est créée. Le nom vide et l’âge hors limites déclenchent chacun une `InvalidUserException` consignée dans `error.log`.
