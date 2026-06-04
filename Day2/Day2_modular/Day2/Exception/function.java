package Day2.Exception;
public class function {
    
    public static void check_age(int age){
        int MIN_AGE = 22;

        if(age >= MIN_AGE){
            System.out.println("Eligible");
        } else {
            System.out.println("Not Eligible!");
        }

    }

    // Run
    public static void main(String[] args) {
        check_age(11);
    }

    
}
