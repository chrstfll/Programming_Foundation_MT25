import csv

def baca_file(file_path): 
    data = []

    with open(file_path, "r", newline="", encoding="utf-8") as file:
        reader = csv.DictReader(file, delimiter=",")
        for row in reader:
            customer = {
                "nama": row["name"],
                "usia": int(row["age"]),
                "penghasilan": float(row["salary"])
            }

            data.append(customer)
    
    return data