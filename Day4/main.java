import java.util.HashMap;
import java.util.List;

import model.RiskAssessment;
import model.Customer;


public class main {
    public static void main(String[] args) {
            String filePath = args[0];

            HashMap<String, Integer> summary = new HashMap<>();
            summary.put("Eligible", 0);
            summary.put("Not Eligible", 0);
            summary.put("Manual Review", 0);

        try {
            List<Customer> data = bacaData.fileReader(filePath); // method
            RiskAssessment assess = new RiskAssessment();
            for (Customer row : data) {
                String decision = assess.assess(row);
                System.out.println("Nama : " + row.name);
                System.out.println("Usia : " + row.age);
                System.out.println("Penghasilan : " + row.salary);
                System.out.println("Kepuusan Final : " + decision);
                System.out.println("===========================");
                
                updateSummary(summary, decision);
                
            }
            
            printSummary(summary);
            System.out.println("Selesai Guys!");
        } catch (Exception error) {
            System.out.println("Gagal membaca file: " + error.getMessage());
        }
    }

    public static void updateSummary(HashMap<String, Integer> summary, String decision){

        summary.put(decision, summary.get(decision) + 1);
    }

    public static void printSummary(HashMap<String, Integer> summary){

        System.out.println();
        System.out.println("Summary: " + summary);
    }
    
}
