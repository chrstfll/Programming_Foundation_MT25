package Day2.Modularity_Java.ReadFiles;

public class EligibleCheck {

    public static String checkEligible (String name, Integer age, Double salary) {

        final int MIN_AGE = 22;
        final double MANUAL_REVIEW_SALARY = 3_000_000;
        final double ELIGIBLE_SALARY = 8_000_000;
        String decision;

        if(age <= MIN_AGE) {
            decision = "Not Eligible!";
        } else if (salary >= ELIGIBLE_SALARY) {
            decision = "Eligible Salary!";
        } else if (salary >= MANUAL_REVIEW_SALARY) {
            decision = "Manual Review!";
        } else {
            decision = "Not Eligible!";
        }

        return decision;

    }

    
}
