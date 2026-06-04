package Day2;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class day2_6 {
    public static void main(String[] args) {
        String csvFile = "C:\\Users\\74520\\Desktop\\Belajar\\customers.csv";
        String line;
        String delimiter = ",";

        try (BufferedReader br = new BufferedReader(new FileReader(csvFile))) {
            // Skip header line
            br.readLine();

            while ((line = br.readLine()) != null) {
                String[] data = line.split(delimiter);

                if (data.length < 3) {
                    System.out.println("Skipping invalid row: " + line);
                    continue;
                }

                try {
                    String name = data[0].trim();
                    int age = Integer.parseInt(data[1].trim());
                    double salary = Double.parseDouble(data[2].trim());

                    // process
                    String decision = day2_sumber.logic(name, age, salary);

                    // output
                    day2_sumber.displayResult(name, decision);

                } catch (NumberFormatException e) {
                    System.out.println("Skipping row with invalid number format: " + line);
                }
            }

        } catch (IOException e) {
            System.out.println("Error reading file: " + e.getMessage());
        }
    }
}