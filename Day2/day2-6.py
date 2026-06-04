import sys
from day2_24 import (asses_customer, display_result, read_customers_from_csv)

if len(sys.argv) < 2:
    print(f'Usage: python {sys.argv[0]} <filename>')
else:
    filename = sys.argv[1]
    customers = read_customers_from_csv(filename)

    if len(customers) == 0:
        exit()

    for customer in customers:
        name = customer["name"]
        age = int(customer["age"])
        salary = float(customer["salary"])
        
        print(f"name: {name}, age: {age}, salary: {salary}")
        
        decision = asses_customer(age, salary)
        display_result(name, decision)