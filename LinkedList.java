// LinkedList.java
// Mengelola kumpulan Node (data buku) sebagai Single Linked List

public class LinkedList {
    private Node head;
    private int jumlahBuku;

    public LinkedList() {
        this.head = null;
        this.jumlahBuku = 0;
    }

    // Tambah Buku (Push) -> data baru selalu ditambahkan di AKHIR daftar
    public void tambahBuku(String kodeBuku, String judul, String penulis) {
        Node baru = new Node(kodeBuku, judul, penulis);

        if (head == null) {
            head = baru;
        } else {
            Node current = head;
            while (current.next != null) {
                current = current.next;
            }
            current.next = baru;
        }
        jumlahBuku++;
        System.out.println("Data berhasil ditambahkan!");
    }

    // Hapus Buku (Pop) -> menghapus data buku TERAKHIR dari daftar
    public void hapusBuku() {
        if (head == null) {
            System.out.println("Tidak ada data untuk dihapus.");
            return;
        }

        // Kasus khusus: hanya ada satu buku
        if (head.next == null) {
            System.out.println("Buku \"" + head.judul + "\" berhasil dihapus.");
            head = null;
            jumlahBuku--;
            return;
        }

        // Telusuri sampai node kedua dari belakang
        Node current = head;
        while (current.next.next != null) {
            current = current.next;
        }
        System.out.println("Buku \"" + current.next.judul + "\" berhasil dihapus.");
        current.next = null;
        jumlahBuku--;
    }

    // Cari Buku berdasarkan kodeBuku
    public void cariBuku(String kodeBuku) {
        Node current = head;
        while (current != null) {
            if (current.kodeBuku.equalsIgnoreCase(kodeBuku)) {
                System.out.println("Buku ditemukan!");
                System.out.println("Kode    : " + current.kodeBuku);
                System.out.println("Judul   : " + current.judul);
                System.out.println("Penulis : " + current.penulis);
                return;
            }
            current = current.next;
        }
        System.out.println("Buku tidak ditemukan.");
    }

    // Tampilkan semua buku sesuai urutan input, plus total di akhir
    public void tampilkanSemua() {
        if (head == null) {
            System.out.println("Belum ada data buku.");
            return;
        }

        System.out.println("Daftar Buku:");
        Node current = head;
        while (current != null) {
            System.out.println("Kode: " + current.kodeBuku +
                    " | Judul: " + current.judul +
                    " | Penulis: " + current.penulis);
            current = current.next;
        }
        System.out.println("Total Buku: " + jumlahBuku);

        // Info tambahan: soal meminta data uji minimal 5 buku
        if (jumlahBuku < 5) {
            System.out.println("Catatan: data belum mencapai jumlah minimal pengujian (5 buku).");
        }
    }

    public int getJumlahBuku() {
        return jumlahBuku;
    }
}
