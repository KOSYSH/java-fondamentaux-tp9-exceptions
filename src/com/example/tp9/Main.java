package com.example.tp9;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

public class Main {
    public static void main(String[] args) throws IOException {
        System.out.println("=== Exception non vérifiée : ArithmeticException ===");
        try {
            int divisor = 0;
            System.out.println(10 / divisor);
        } catch (ArithmeticException exception) {
            System.out.println("Erreur arithmétique capturée.");
            exception.printStackTrace(System.out);
        }

        System.out.println("\n=== Exercice 1 · Calculatrice ===");
        Calculator calculator = new Calculator();
        System.out.println("5 + 3 = " + calculator.add(5, 3));
        System.out.println("10 / 2 = " + calculator.divide(10, 2));
        try {
            calculator.divide(10, 0);
        } catch (IllegalArgumentException exception) {
            System.out.println("10 / 0 → " + exception.getMessage());
        }

        System.out.println("\n=== Exercice 2 · Lecture et gestion des ressources ===");
        FileReaderUtil reader = new FileReaderUtil();
        String sample = "data/exemple.txt";
        String missing = "inexistant.txt";
        System.out.println("throws IOException · erreur traitée par l'appelant");
        try {
            reader.readFile(sample);
            reader.readFile(missing);
        } catch (IOException exception) {
            System.out.println("IOException reçue : " + exception.getMessage());
        }

        System.out.println("try/catch/finally · fermeture explicite");
        reader.readFileSafely(sample);
        System.out.println("try-with-resources · fermeture automatique");
        reader.readFileModern(sample);
        reader.readFileModern(missing);

        System.out.println("\n=== Exercice 3 · Validation d'un utilisateur ===");
        createUser("Alice", 25);
        createUser("", 150);
        createUser("Bob", 150);

        System.out.println("\n=== Exercice 4 · Dernières entrées dans error.log ===");
        List<String> entries = Files.readAllLines(Path.of("error.log"));
        entries.stream().skip(Math.max(0, entries.size() - 2)).forEach(System.out::println);
        System.out.println("=== Fin du TP9 ===");
    }

    private static void createUser(String username, int age) {
        try {
            User user = new User(username, age);
            System.out.printf("Profil créé : %s, %d ans%n", user.getUsername(), user.getAge());
        } catch (InvalidUserException exception) {
            System.out.println("InvalidUserException : " + exception.getMessage());
            LoggerUtil.logError(exception.getMessage());
        }
    }
}
