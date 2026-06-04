public class day1_3 {
    public static void main(String[] args) {
        int age = 21;
        int salary = 400000;

        final int MIN_AGE = 20;
        final int MIN_SALARY = 300000;

        System.out.println(age >= MIN_AGE);
        System.out.println(salary >= MIN_SALARY);
        System.out.println(age >= MIN_AGE && salary >= MIN_SALARY);
    }
}
