package com.example.tp9;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.nio.charset.StandardCharsets;

public class FileReaderUtil {
    public void readFile(String filePath) throws IOException {
        try (BufferedReader reader = open(filePath)) {
            printLines(reader);
        }
    }

    public void readFileSafely(String filePath) {
        BufferedReader reader = null;
        try {
            reader = open(filePath);
            printLines(reader);
        } catch (IOException exception) {
            System.out.println("Erreur lors de la lecture : " + exception.getMessage());
        } finally {
            if (reader != null) {
                try {
                    reader.close();
                    System.out.println("Lecteur fermé dans finally.");
                } catch (IOException exception) {
                    System.out.println("Erreur lors de la fermeture : " + exception.getMessage());
                }
            }
        }
    }

    public void readFileModern(String filePath) {
        try (BufferedReader reader = open(filePath)) {
            printLines(reader);
        } catch (IOException exception) {
            System.out.println("Erreur d'E/S avec le fichier : " + exception.getMessage());
        }
    }

    private BufferedReader open(String filePath) throws IOException {
        return new BufferedReader(new FileReader(filePath, StandardCharsets.UTF_8));
    }

    private void printLines(BufferedReader reader) throws IOException {
        String line;
        while ((line = reader.readLine()) != null) {
            System.out.println(line);
        }
    }
}
