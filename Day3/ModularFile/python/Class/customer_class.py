class Customer:
    def __init__(self, name, age, salary, existing_loan):
        self.name = name
        self.age = age
        self.salary = salary
        self.existing_loan = existing_loan

    def show_sumary(self):
        print("Customer: ", self.name)
        print("Age: ", self.age)
        print("salary: ", self.salary)
        print("Existing loan: ", self.existing_loan)

    # membuat DBR
    def dbr(self):
        dbr = (self.existing_loan / self.salary) * 100
        return dbr

# creating on instance
customer1 = Customer("Rina", 24, 8500000, 2000000)

customer1.show_sumary()
print()
print(f"Name: {customer1.name}, DBR: {customer1.dbr()}")
