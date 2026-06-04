import java.util.InputMismatchException;
import java.util.Scanner;

public class day2_1 {

    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
            
        try {
            System.out.println("Masukkan umur anda: ");
            int umur = scan.nextInt();

            System.out.println("Umur anda tahun depan: " + (umur + 1));
        } catch (InputMismatchException e) {
            System.out.println("Masukkan umur berupa angka");
        }
    }
    
}

