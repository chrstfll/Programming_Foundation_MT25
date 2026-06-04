from day2_4 import logic, main, display, ask_continue

# membaca file (hardcoded: customers.csv)
# nama, age, salary

while True:
    try:
        #input
        Nama, umur, penghasilan = main()

        #logic
        decision = logic(umur, penghasilan)

        #output
        display(Nama, decision)
    
        # ask continue
        if ask_continue():
            print("Program selesai")
            break

    except ValueError:
        print("Invalid input")

    

    

