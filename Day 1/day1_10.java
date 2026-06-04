import java.util.Scanner;

public class day1_10 {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);

        while(true) {
            System.out.println("Hallo");
            System.out.println("Y/N?");
            String answer = scan.nextLine();
            
            if(answer.equalsIgnoreCase("Y")){
                continue;
            }
            else if(answer.equalsIgnoreCase("N")){
                break;
            }
            else{
                System.out.println("Input tidak sesuai");
                break;
            }
        }
    }
}
