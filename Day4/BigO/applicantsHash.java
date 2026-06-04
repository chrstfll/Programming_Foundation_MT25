package BigO;

import java.util.Arrays;
import java.util.HashSet;


public class applicantsHash {
    public static void main(String[] args) {
        String[] applicants = {
            "Rina", "Budi", "Andi", "Sari"
        };

        String[] existingLoan = {
            "Budi", "Budi", "Sari"
        };
        
        // hilangkan duplikasi
        HashSet<String> existingLoanSet = new HashSet<>(
            Arrays.asList(existingLoan));

        // 3. Perulangan untuk mengecek data
        for (String customer : applicants) {
            // Di Java, kata kunci "in" diganti dengan fungsi ".contains()"
            if (existingLoanSet.contains(customer)) {
                System.out.println(customer + " punya existing loan, manual review");
            } else {
                System.out.println(customer + " Proses normal");
            }
        }
    }
}
