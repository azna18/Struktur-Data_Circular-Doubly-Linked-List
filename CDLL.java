import java.util.Scanner;

public class BeritaCDLL {

    static class Node {
        String berita;
        Node next, prev;

        Node(String berita) {
            this.berita = berita;
        }
    }

    static Node head = null;
    static int size = 0;

    // 1. Insert di akhir 
    static void insert(String berita) {
        Node newNode = new Node(berita);

        if (head == null) {
            head = newNode;
            head.next = head;
            head.prev = head;
        } else {
            Node tail = head.prev;

            tail.next = newNode;
            newNode.prev = tail;

            newNode.next = head;
            head.prev = newNode;
        }

        size++;
        System.out.println("Berita berhasil ditambahkan!");
    }

    // 2. Delete berdasarkan posisi
    static void delete(int posisi) {
        if (head == null || posisi < 1 || posisi > size) {
            System.out.println("Posisi tidak valid!");
            return;
        }

        Node temp = head;

        if (size == 1) {
            head = null;
        } else {
            for (int i = 1; i < posisi; i++) {
                temp = temp.next;
            }

            temp.prev.next = temp.next;
            temp.next.prev = temp.prev;

            if (temp == head) {
                head = temp.next;
            }
        }

        size--;
        System.out.println("Berita berhasil dihapus!");
    }

    // 3. Tampil Forward (delay 3 detik)
    static void tampilForward() {
        if (head == null) {
            System.out.println("Belum ada berita!");
            return;
        }

        Node temp = head;
        int no = 1;

        do {
            System.out.println(no + ". " + temp.berita);
            temp = temp.next;
            no++;

            try {
                Thread.sleep(3000);
            } catch (InterruptedException e) {
                System.out.println(e);
            }

        } while (temp != head);
    }

    // 4. Tampil Backward (delay 3 detik)
    static void tampilBackward() {
        if (head == null) {
            System.out.println("Belum ada berita!");
            return;
        }

        Node temp = head.prev; // mulai dari tail
        int no = size;

        do {
            System.out.println(no + ". " + temp.berita);
            temp = temp.prev;
            no--;

            try {
                Thread.sleep(3000);
            } catch (InterruptedException e) {
                System.out.println(e);
            }

        } while (temp != head.prev);
    }

    // 5. Tampil berita tertentu
    static void tampilTertentu(int posisi) {
        if (head == null || posisi < 1 || posisi > size) {
            System.out.println("Posisi tidak valid!");
            return;
        }

        Node temp = head;
        for (int i = 1; i < posisi; i++) {
            temp = temp.next;
        }

        System.out.println("Berita ke-" + posisi + ": " + temp.berita);
    }

    // MAIN PROGRAM
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int pilihan;

        do {
            System.out.println("\n===== MENU TEKS BERJALAN =====");
            System.out.println("1. Insert berita");
            System.out.println("2. Hapus berita");
            System.out.println("3. Tampilkan Forward");
            System.out.println("4. Tampilkan Backward");
            System.out.println("5. Tampil berita tertentu");
            System.out.println("6. Exit");
            System.out.print("Pilih menu: ");
            pilihan = input.nextInt();
            input.nextLine();

            switch (pilihan) {
                case 1:
                    System.out.print("Masukkan teks berita: ");
                    String berita = input.nextLine();
                    insert(berita);
                    break;

                case 2:
                    System.out.print("Masukkan nomor berita yang dihapus: ");
                    int hapus = input.nextInt();
                    delete(hapus);
                    break;

                case 3:
                    tampilForward();
                    break;

                case 4:
                    tampilBackward();
                    break;

                case 5:
                    System.out.print("Masukkan nomor berita: ");
                    int lihat = input.nextInt();
                    tampilTertentu(lihat);
                    break;

                case 6:
                    System.out.println("Program selesai.");
                    break;

                default:
                    System.out.println("Pilihan tidak valid!");
            }

        } while (pilihan != 6);
    }
}
