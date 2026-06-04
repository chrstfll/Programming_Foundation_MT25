package Day2.Exception;
import java.util.Scanner;

public class exception {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        try{
            System.out.print("Masukan usiamu : ");
            int usia = input.nextInt();
            System.out.println("Usia kamu adalah : " + usia);
        }
        catch(Exception e ){
            System.out.println("Eror Pak");
        }
        input.close();
        

    }
}
