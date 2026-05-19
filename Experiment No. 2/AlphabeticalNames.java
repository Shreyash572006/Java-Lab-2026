//Write a Java program to arrange 10 names in alphabetical order.

import java.util.Scanner;
import java.util.Arrays;

public class AlphabeticalNames {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String[] names = new String[10];

        for (int i = 0; i < 10; i++) {
            System.out.print("Enter name " + (i + 1) + ": ");
            names[i] = sc.nextLine();
        }

        Arrays.sort(names);

        for (int i = 0; i < 10; i++) {
            System.out.println(names[i]);
        }
    }
}
