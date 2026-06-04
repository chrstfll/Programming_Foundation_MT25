while True:
    user = input("y or n?").lower()
    if user in ['y']:
        print('Hello')
        continue
    elif user in ['n']:
        print("bye")
        break
    else:
        print("input tidak sesuai")
        break
