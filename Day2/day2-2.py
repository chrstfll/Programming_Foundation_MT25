MIN_AGE = 21
MIN_SALARY = 3000000
SALARY = 8000000

while True:
    try:
        user = input('Lanjut atau tidak (Y/N?)').lower()
        if user in ['y']:
            Nama = input("Masukkan nama anda: ")
            if not Nama.replace(" ", " ").isalpha():
                raise Exception("Nama harus berupa huruf")
            
            umur = int(input("Masukkan umur anda: "))
            penghasilan = float(input("Masukkan penghasilan anda: "))

            print("Nama: ", Nama)
            print("Umur: ", umur)
            print("Penghasilan: ", penghasilan)

            if umur >= MIN_AGE and penghasilan >= SALARY:
                decision = "Auto Approve"
            elif umur >= MIN_AGE and MIN_SALARY <= penghasilan <= SALARY:
                decision = "Review Manual"
            else:
                decision = "Tidak eligible"
            
            # DONT DRY (Dont repeat your self)
            print(f"{Nama}, "is", {decision}")

        elif user in ['n']:
            print("Bye")
            break

        else:
            print("input tidak sesuai")
            break

    except ValueError:
        print("Invalid Input, masukkan input angka")
    
    except Exception as e:
        print(f"{e}")



