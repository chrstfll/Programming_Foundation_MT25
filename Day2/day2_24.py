import csv

def asses_customer(umur, penghasilan):
    MIN_AGE = 21
    MIN_SALARY = 3000000
    SALARY = 8000000

    if umur >= MIN_AGE and penghasilan >= SALARY:
        decision = "Auto Approve"
    elif umur >= MIN_AGE and MIN_SALARY <= penghasilan <= SALARY:
        decision = "Review Manual"
    else:
        decision = "Tidak eligible"
    return decision

def read_customers_from_csv(filename):
    customer = []
    
    try:
        with open(filename, "r") as file:
            reader = csv.DictReader(file)
            
            for row in reader:
                name = row["name"]
                age = int(row["age"])
                salary = float(row["salary"])
                
                customer.append({
                    "name": name,
                    "age": age,
                    "salary": salary
                })
            return customer
        
    except FileNotFoundError:
        print("File not Found:", filename)

        return[]

def get_customer_input():
    Nama = input("Masukkan nama anda: ")  
    umur = int(input("Masukkan umur anda: "))
    penghasilan = float(input("Masukkan penghasilan anda: "))

    return Nama, umur, penghasilan

def display_result(Nama, decision):
    print(f"{Nama}, {decision}")

def ask_continue():
    lanjut = input('Lanjut atau tidak (Y/N?)').lower()
    return lanjut.lower() not in ['y', 'yes', 'ya']


