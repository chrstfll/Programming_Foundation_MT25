from baca_data import baca_file
from logical_function import eligible_check

file_path = r"C:\Users\74520\Desktop\Belajar\Day2_modular\Day2\Modularity_Python\data.csv"

data = baca_file(file_path) # return data 
for row in (data):
    name = row['nama']
    age = int(row['usia'])
    salary = float(row['penghasilan'])

    decision = eligible_check(age, salary)
    print(f"Nama {name}, Usia {age}, Salary Rp.{salary} -> Decision : {decision}")