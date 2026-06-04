package Day2.Modularity_Java.ReadFiles;

import java.util.List;

public class MainUsingFiles {
    public static void main(String[] args) {
        String filePath = "C:\\Users\\74520\\Desktop\\Belajar\\Day2_modular\\Day2\\Modularity_Java\\ReadFiles\\customers.csv";

        try {
            List<InputHolder> data = BacaData.bacaFile(filePath); // method

            for (InputHolder row : data) {
                String decision = EligibleCheck.checkEligible(row.name, row.age, row.salary);
                System.out.println("Nama " + row.name + ", Usia " + row.age + ", Salary Rp." + row.salary + " -> Decision : " + decision);
            }
            System.out.println("Selesai Guys!");
        } catch (Exception error) {
            System.out.println("Gagal membaca file: " + error.getMessage());
        }
    }
}


