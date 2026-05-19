/*
Develop a Java program that performs the following operations:

* Accept student information such as name, age, weight, height, city, and phone number from the user.
* Store this information in a file using `DataOutputStream` along with `FileOutputStream`.
* Retrieve and display the data using `DataInputStream` along with `FileInputStream`.

*/

import java.io.DataOutputStream;
import java.io.DataInputStream;
import java.io.FileOutputStream;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.Scanner;

public class StudentDataProgram {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        try {
            System.out.print("Enter Name: ");
            String name = sc.nextLine();

            System.out.print("Enter Age: ");
            int age = sc.nextInt();

            System.out.print("Enter Weight: ");
            double weight = sc.nextDouble();

            System.out.print("Enter Height: ");
            double height = sc.nextDouble();
            sc.nextLine();

            System.out.print("Enter City: ");
            String city = sc.nextLine();

            System.out.print("Enter Phone Number: ");
            String phone = sc.nextLine();

            DataOutputStream dos = new DataOutputStream(new FileOutputStream("student.dat"));
            dos.writeUTF(name);
            dos.writeInt(age);
            dos.writeDouble(weight);
            dos.writeDouble(height);
            dos.writeUTF(city);
            dos.writeUTF(phone);
            dos.close();

            DataInputStream dis = new DataInputStream(new FileInputStream("student.dat"));
            System.out.println("\nRetrieved Data:");
            System.out.println("Name: " + dis.readUTF());
            System.out.println("Age: " + dis.readInt());
            System.out.println("Weight: " + dis.readDouble());
            System.out.println("Height: " + dis.readDouble());
            System.out.println("City: " + dis.readUTF());
            System.out.println("Phone: " + dis.readUTF());
            dis.close();

        } catch (IOException e) {
            System.out.println("Error: " + e.getMessage());
        }

        sc.close();
    }
}