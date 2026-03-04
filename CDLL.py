import time

class Node:
    def __init__(self, berita):
        self.berita = berita
        self.next = None
        self.prev = None


class BeritaCDLL:
    def __init__(self):
        self.head = None
        self.size = 0

    # 1. Insert di akhir
    def insert(self, berita):
        new_node = Node(berita)

        if self.head is None:
            self.head = new_node
            self.head.next = self.head
            self.head.prev = self.head
        else:
            tail = self.head.prev
            tail.next = new_node
            new_node.prev = tail
            new_node.next = self.head
            self.head.prev = new_node

        self.size += 1
        print("Berita berhasil ditambahkan!")

    # 2. Delete berdasarkan posisi
    def delete(self, posisi):
        if self.head is None or posisi < 1 or posisi > self.size:
            print("Posisi tidak valid!")
            return

        temp = self.head

        if self.size == 1:
            self.head = None
        else:
            for _ in range(1, posisi):
                temp = temp.next

            temp.prev.next = temp.next
            temp.next.prev = temp.prev

            if temp == self.head:
                self.head = temp.next

        self.size -= 1
        print("Berita berhasil dihapus!")

    # 3. Tampil Forward
    def tampil_forward(self):
        if self.head is None:
            print("Belum ada berita!")
            return

        temp = self.head
        no = 1

        while True:
            print(f"{no}. {temp.berita}")
            time.sleep(3)
            temp = temp.next
            no += 1
            if temp == self.head:
                break

    # 4. Tampil Backward
    def tampil_backward(self):
        if self.head is None:
            print("Belum ada berita!")
            return

        temp = self.head.prev
        no = self.size

        while True:
            print(f"{no}. {temp.berita}")
            time.sleep(3)
            temp = temp.prev
            no -= 1
            if temp == self.head.prev:
                break

    # 5. Tampil berita tertentu
    def tampil_tertentu(self, posisi):
        if self.head is None or posisi < 1 or posisi > self.size:
            print("Posisi tidak valid!")
            return

        temp = self.head
        for _ in range(1, posisi):
            temp = temp.next

        print(f"Berita ke-{posisi}: {temp.berita}")


# MAIN PROGRAM
cdll = BeritaCDLL()

while True:
    print("\n===== MENU TEKS BERJALAN =====")
    print("1. Insert berita")
    print("2. Hapus berita")
    print("3. Tampilkan Forward")
    print("4. Tampilkan Backward")
    print("5. Tampil berita tertentu")
    print("6. Exit")

    pilihan = int(input("Pilih menu: "))

    if pilihan == 1:
        berita = input("Masukkan teks berita: ")
        cdll.insert(berita)

    elif pilihan == 2:
        hapus = int(input("Masukkan nomor berita yang dihapus: "))
        cdll.delete(hapus)

    elif pilihan == 3:
        cdll.tampil_forward()

    elif pilihan == 4:
        cdll.tampil_backward()

    elif pilihan == 5:
        lihat = int(input("Masukkan nomor berita: "))
        cdll.tampil_tertentu(lihat)

    elif pilihan == 6:
        print("Program selesai.")
        break

    else:
        print("Pilihan tidak valid!")
