def check_age (age) :
    MIN_AGE = 22

    if age >= MIN_AGE:
        decision = "Eligibel!"
    else :
        decision = "Not Eligibel!"
    print(f"Usia anda adalah {age} dan -> ", decision)

age = int(input("Masukan Usia anda: "))
check_age(age)
