MIN_AGE = 21
MIN_SALARY = 3000000

while True:
    user = input('Lanjut atau tidak (Y/N?)').lower()
    if user in ['y']:
        Nama = input("Masukkan nama anda: ")
        umur = int(input("Masukkan umur anda: "))
        penghasilan = float(input("Masukkan penghasilan anda: "))
        print("Nama: ", Nama)
        print("Umur: ", umur)
        print("Penghasilan: ", penghasilan)

        if umur >= MIN_AGE and penghasilan >= MIN_SALARY:
            print("STATUS: Selamat, anda Eligible")
        else:
            print("STATUS: Maaf, anda tidak eligible")

    elif user in ['n']:
        print("Bye")
        break

    else:
        print("input tidak sesuai")
        break



