package com.example;

import java.io.*;
import java.nio.file.*;

public class App {

    public static void main(String[] args) {

        // Immutable String
        String s = "Hello";
        s.concat(" World");
        System.out.println("Immutable String: " + s);

        s = s.concat(" World");
        System.out.println("After Concatenation: " + s);

        try {
            Files.copy(Paths.get("source.txt"),
                       Paths.get("destination.txt"),
                       StandardCopyOption.REPLACE_EXISTING);

            System.out.println("File copied successfully");

            BufferedReader br = new BufferedReader(
                    new FileReader("destination.txt"));

            String line;
            while ((line = br.readLine()) != null) {
                System.out.println(line);
            }

            br.close();

        } catch (Exception e) {
            System.out.println(e);
        }
    }
}
