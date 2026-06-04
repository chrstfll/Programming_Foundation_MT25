from Day2.Modularity_Python.input_function import get_customer_input
from Day2.Modularity_Python.logical_function import eligible_check
from Day2.Modularity_Python.display_function import display_result

try:
    while True :
        nama, umur, penghasilan = get_customer_input()
        decision = eligible_check(umur, penghasilan)
        display_result(nama, decision)
    
except ValueError as error:
    print(error)
