package BigO;

import java.util.ArrayList;
import java.util.List;

public class applicants {
    public static void main(String[] args) {
        // 1. Membuat List untuk applicants
        List<String> applicants = new ArrayList<>();
        applicants.add("Rina");
        applicants.add("Budi");
        applicants.add("Andi");
        applicants.add("Sari");

        // 2. Membuat Set untuk existing_loan (biar cepat pakai HashSet)
        List<String> existingLoan = new ArrayList<>();
        existingLoan.add("Budi");
        existingLoan.add("Sari");

        // 3. Perulangan untuk mengecek data
        for (String customer : applicants) {
            // Menggunakan .contains() bawaan List biasa
            if (existingLoan.contains(customer)) {
                System.out.println(customer + " punya existing loan, manual review");
            } else {
                System.out.println(customer + " Proses normal");
            }
        }
    }
}