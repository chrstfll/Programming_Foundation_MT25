package Day2.Exception;
import java.util.Scanner;

public class exceptionlogic {
   public static void main(String[] args) {
    Scanner input = new Scanner(System.in);
    String nama;
    
        System.out.print("Masukan Nama : ");
        nama = input.nextLine();
        input.close();

        if (!nama.matches("[a-zA-Z]+")) {
            throw new IllegalArgumentException("Woi");
        }
        
        System.out.println("nama anda adalah : " + nama);

}
}
