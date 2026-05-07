package ex1;


import java.io.*;
import java.nio.file.*;
import java.util.*;

public class TestCopy2 {
    public static void main(String[] args) throws IOException {

        Path inputPath  = Paths.get("c:\\fichiers\\ini.txt");
        Path outputPath = Paths.get("c:\\fichiers\\out.txt");

        List<String> lignes = Files.readAllLines(inputPath);

        List<String> lignesAvecIndice = new ArrayList<>();
        for (int i = 0; i < lignes.size(); i++) {
            lignesAvecIndice.add((i + 1) + " " + lignes.get(i));
        }

        Files.write(outputPath, lignesAvecIndice);

        System.out.println("Copie terminee avec succes !");
    }
}