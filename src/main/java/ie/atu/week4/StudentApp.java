package ie.atu.week4;

import java.io.*;
import java.util.Scanner;

public class StudentApp {
    private static final String FILE = "students.txt";
    private static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        //Exception handling with recovery
        int age = -1;
        while (age < 0) {
            System.out.print("Enter your age: ");
            String text = sc.nextLine();
            try {
                age = Integer.parseInt(text);
                if (age < 0) {
                    System.out.println("Age cannot be negative. Try again.");
                } else {
                    System.out.println("Thanks! You entered age " + age);
                    break;
                }
            } catch (NumberFormatException e) {
                System.out.println("Invalid input: '" + text + "' is not a number.");
            }
        }

        //Write one line to file
        System.out.print("Enter a name to save: ");
        String name = sc.nextLine();
        try (PrintWriter out = new PrintWriter(new FileWriter(FILE, true))) {
            out.println(name);
            System.out.println("Saved to " + FILE);
        } catch (IOException ex) {
            System.out.println("Could not write to file: " + ex.getMessage());
        }

        //Read file back
        BufferedReader br = null;
        try {
            br = new BufferedReader(new FileReader(FILE));
            System.out.println("Contents of " + FILE + ":");
            String line;
            while ((line = br.readLine()) != null) {
                System.out.println(" " + line);
            }
        } catch (FileNotFoundException ex) {
            System.out.println("File not found: " + FILE);
        } catch (IOException ex) {
            System.out.println("Could not read file: " + ex.getMessage());
        } finally {
            if (br != null) {
                try {
                    br.close();
                } catch (IOException closeEx) {
                    System.out.println("Could not close file: " + closeEx.getMessage());
                }
            }
        }
    }
}