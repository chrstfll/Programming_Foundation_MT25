aplicants = [
    "Rina",
    "Budi",
    "Andi",
    "Sari"
]
    
existing_loan = [
    "Budi",
    "Sari"
]

existing_loan_set = set(existing_loan)

for customer in aplicants:
    if customer in existing_loan_set:
        print(customer, "punya existing loan, manual review")
    else :
        print(customer, "Proses normal")

