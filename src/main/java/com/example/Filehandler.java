package com.example;

import java.io.File;
import java.util.Scanner;

public class Filehandler {
    public static void readContent() {
        try{
            tryreadContent();
        } catch (Exception e) {
            System.err.println("Hiba! A fájl nem található!");
            System.err.println(e.getMessage());
            }
        }
    

    public static void tryreadContent()
     throws Exception {
        File file =new File("adat.txt");
        Scanner scanner = new Scanner(file);

        while (scanner.hasNextLine()) {

           String line = scanner.nextLine();
             System.out.println(line);
        }

        scanner.close();

        }
    }
    

