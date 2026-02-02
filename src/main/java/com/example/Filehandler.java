package com.example;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class Filehandler {
    public static void readContent() throws FileNotFoundException {
        File file = new File("adat.txt");
        Scanner sc = new Scanner(file);
        while(sc.hasNext()) {
            String line = sc.nextLine();
            System.out.println(line);
        }
        sc.close();
    }
}