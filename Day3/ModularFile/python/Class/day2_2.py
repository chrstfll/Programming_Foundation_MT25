class Customer:
    def __init__(self, name, age, salary):
        self.name = name
        self.age = age
        self.salary = salary

    def show_sumary(self):
        print("Nama: ", self.name)
        print("Age: ", self.age)
        print("Salary: ", self.salary)
        
class RiskAssessor:
    def assess(self, Customer):
        if Customer.age < 21:
            return "Not Eligible"
        elif Customer.salary >= 8000000:
            return "Eligible"
        elif Customer.salary >= 3000000:
            return "Manual Review"
        else:
            return "Not Eligible"

