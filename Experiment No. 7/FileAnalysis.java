/*
Write a Java program to read a text file and compute the following:

* The total number of vowels in the file.
* The total number of words in the file.
* The number of times the character `'a'` appears in the file.

*/

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class FileAnalysis {
    public static void main(String[] args) {
        String filePath = "E:\\\\College Sem 4 Practicals\\\\sample.txt";
        int vowelCount = 0;
        int wordCount = 0;
        int aCount = 0;

        try {
            BufferedReader br = new BufferedReader(new FileReader(filePath));
            String line;

            while ((line = br.readLine()) != null) {
                String lowerLine = line.toLowerCase();

                for (int i = 0; i < lowerLine.length(); i++) {
                    char ch = lowerLine.charAt(i);
                    if (ch == 'a' || ch == 'e' || ch == 'i' || ch == 'o' || ch == 'u') {
                        vowelCount++;
                    }
                    if (ch == 'a') {
                        aCount++;
                    }
                }

                String[] words = line.trim().split("\\s+");
                if (!line.trim().isEmpty()) {
                    wordCount += words.length;
                }
            }

            br.close();

            System.out.println("Total vowels: " + vowelCount);
            System.out.println("Total words: " + wordCount);
            System.out.println("Number of times 'a' appears: " + aCount);

        } catch (IOException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}