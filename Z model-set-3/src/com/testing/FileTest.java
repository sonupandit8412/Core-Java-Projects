package com.testing;

import com.testing.*;

import java.io.BufferedReader;

import java.io.FileReader;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.stream.Stream;

public class FileTest {
    public static void main(String[] args) {
        String folderPath = "D:\\ADR\\"; // Specify the folder path here

        try (Stream<Path> paths = Files.walk(Paths.get(folderPath))) {
            paths.filter(Files::isRegularFile)
                .filter(path -> path.toString().endsWith(".txt"))
                .forEach(path -> {
                    try (BufferedReader reader = new BufferedReader(new FileReader(path.toString()))) {
                        String line;
                        while ((line = reader.readLine()) != null) {
                            // Process each line of the file
                            System.out.println("Line: "+line);
                        }
                    } catch (IOException e) {
                        System.err.println("Error reading file: " + path);
                        e.printStackTrace();
                    }
                });
        } catch (IOException e) {
            System.err.println("Error accessing folder: " + folderPath);
            e.printStackTrace();
        }
    }
}
