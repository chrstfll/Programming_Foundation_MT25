from day2_2 import Customer, RiskAssessor

def main():
    customer1 = Customer("Rina", 24, 8500000)
    assessor = RiskAssessor()
    customer1.show_sumary()
    print(assessor.assess(customer1))

main()
