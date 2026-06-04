public class day1_4 {
    public static void main(String[] args) {
        String name = "dimas";
        int age = 22;
        final int MIN_AGE = 20;

        // if (age >= MIN_AGE){
        //     System.out.println(name + " is Eligible by Age");
        // } else{
        //     System.out.println(name + " is not Eligible by Age");
        // }

        // one liner (ternary operator)
        System.out.println(age >= MIN_AGE? name + " is Eligible by Age" : name + " is not Eligible by Age");
    }
}
