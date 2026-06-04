package Day3.ModularFile.java;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.InputMismatchException;
import java.util.Scanner;

public class Javafunction {
    public static String checkEligible (int age, double salary){
        final int MIN_AGE = 21;
        final double MIN_ELIGIBLE_SALARY = 3_000_000;
        final double AUTO_ELIGIBLE_SALARY = 8_000_000;
        String decision;
        if(age >= MIN_AGE && salary >= AUTO_ELIGIBLE_SALARY){
            decision = "Eligible";
        } else if (age >= MIN_AGE && salary >= MIN_ELIGIBLE_SALARY && salary < AUTO_ELIGIBLE_SALARY){
            decision = "Manual Review";
        } else {
            decision = "NOT ELIGIBLE";
        }
        return decision;
    }

    // public static void printInfo (String nama, int age, double salary, String decision){
    public static void printInfo (String nama, String decision){
        System.out.println("Nama : " + nama + " ---------> " + decision);
        // System.out.println("Umur : " + age);
        // System.out.printf("salary : %.0f%n", salary);
        // System.out.println("Status : " + decision);
    }

    public static Object[] input_Data(Scanner input){
        System.out.print("Nama : ");
        String name = input.next();

        if(!name.matches("[a-zA-Z ]+")){
            throw new InputMismatchException("Nama Harus Huruf Semua");
        }

        System.out.print("Age : ");
        int age = Integer.parseInt(input.next());

        System.out.print("salary : ");
        double salary = Double.parseDouble(input.next());

        return new Object[] {name, age, salary};
    }

    public static boolean askContinue (Scanner input) {
        System.out.print("Mau Lanjut atau tidak ? (y/n)");
        String lanjut = input.next();
        return lanjut.equalsIgnoreCase("y");
    }

    public static void bacaFileCSV (String filename) {
        try{
            BufferedReader reader = new BufferedReader(new FileReader(filename));
            String line;

            reader.readLine();

            while ((line = reader.readLine()) != null) {
                String[] data = line.split(",");
                String name = data[0];
                int age = Integer.parseInt(data[1]);
                double salary = Double.parseDouble(data[2]);

                String decision = Javafunction.checkEligible(age, salary);

                Javafunction.printInfo(name,decision);
            }
            reader.close();
        }
        catch (IOException e) {
            System.out.println("File tidak ada atau tidak bisa dibaca");
        }
    }
}