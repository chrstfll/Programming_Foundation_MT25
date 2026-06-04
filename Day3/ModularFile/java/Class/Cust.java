
// CLASS
public class Cust{
    String name;
    int age;
    double salary;
    double existingLoan;
    

    // CONSTRUCTOR
    public Cust(String name, int age, double salary, double existingLoan){
        this.name = name;
        this.age = age;
        this.salary = salary;
        this.existingLoan = existingLoan;
    }

    public void Show_sumary(){
        double DBR = DBR();
        System.out.println("Customer: " + this.name);
        System.out.println("Age: " + this.age);
        System.out.println("Salary: " + (int) this.salary);
        System.out.println("DBR: " + DBR);
    }

    public double DBR(){
        return(existingLoan/salary)*100;
    }
}


