
public class RiskAssessor{
    public String assess (Cust customer){
        String result;
        if(customer.age < 21){
            result = "Not Eligible";
        } else if(customer.salary >= 8000000){
            result = "Eligible";
        } else if(customer.salary >= 3000000){
            result = "Manual Review";
        } else{
            result = "Not Eligible";
        }
        return result;
    }
}
