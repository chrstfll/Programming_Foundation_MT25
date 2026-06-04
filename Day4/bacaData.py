import csv
from model.template import Customer

def read_customers_from_csv(filename):
    customers = []
    
    try:
        with open(filename, "r") as file:
            reader = csv.DictReader(file, delimiter=',')
            
            for row in reader:
                name = row["name"]
                age = int(row["age"])
                salary = float(row["salary"])
                
                customer = Customer(name, age, salary)
                customers.append(customer)
        return customers
        
    except FileNotFoundError:
        print("File not Found:", filename)

        return[]
    
def print_customer_report(customer, decision):
    print(customer.name, decision)

def update_summary (summary, decision):
    summary[decision] += 1

def print_summary(summary):
    print("\nSummary:")
    print(summary)