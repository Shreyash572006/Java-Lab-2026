/*
Write a Java program that reads data from a `sample.txt` file located outside the program’s directory.

*/

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class ReadSampleFile {
    public static void main(String[] args) {
        String filePath = "E:\\College Sem 4 Practicals\\sample.txt";
        try {
            BufferedReader br = new BufferedReader(new FileReader(filePath));
            String line;
            while ((line = br.readLine()) != null) {
                System.out.println(line);
            }
            br.close();
        } catch (IOException e) {
            System.out.println("Error reading file: " + e.getMessage());
        }
    }
}