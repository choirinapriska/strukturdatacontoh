import java.util.LinkedList;

public class LinkedListContoh {
    public static void main(String[] args) {
        // Membuat Instance/Objek dari LinkedList (library)
        LinkedList<String> buku = new LinkedList<>();
        // Menambahkan Data pada Objek buku
        buku.add("Hujan");
        buku.add("Bumi");
        buku.add("Pulang");
        buku.add("Rindu");
        buku.add("Rasa");

        buku.remove(1);
        // Mencetak/Menampilkan Data
        System.out.println("Nama Buku: " + buku.get(1));
        // Menghitung Jumlah/Ukuran pada Objek LinkedList
        System.out.println("Jumlah Buku: " + buku.size());

    }
}
