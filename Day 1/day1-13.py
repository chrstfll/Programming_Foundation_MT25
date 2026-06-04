# file = open("test2.txt","r")

# # baca isi file
# content = file.read()

# #tampilkan isi file
# print(content)

# #tutup file
# file.close()

# # cara singkat
# with open("test2.txt", "r") as file:
#     content = file.read()
#     print(content)

# # buat file
# with open("data.txt", "w") as file:
#     file.write("Halo apa kabar\n")
#     file.write("Test Test\n")
# print("File berhasil dibuat")

# append existing file
with open("data.txt", "a") as file:
    file.write("Baris ke-3\n")
    file.write("Baris ke-4\n")
print("File berhasil di-append")