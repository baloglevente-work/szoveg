package com.example;

import java.io.File;
import java.util.Scanner;

public class Filehandler {
    public static void readContent() throws Exception {
        File file =new File("adat.txt");
        Scanner scanner = new Scanner(file);

        while (scanner.hasNextLine()) {

             scanner.nextLine();
             System.out.println("aa");
        }

        scanner.close();

        }
    }
    

