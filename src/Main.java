/*
 * Tugas Praktikum 1 - Week 5
 * Data Structures and Algorithm Analysis
 * Nama : Genta Gilang Galuh
 */
public class Main {

    public static void main(String[] args) {
        int[] data = { 10, 20, 30, 40, 50 };

        ArrayOperations arr = new ArrayOperations(data);
        ArrayListOperations list = new ArrayListOperations(data);

        System.out.println("===== DEMO OPERASI DASAR =====");
        System.out.println();

        // traversal
        System.out.print("Array Traversal: ");
        arr.traversal();
        System.out.print("ArrayList Traversal: ");
        list.traversal();
        System.out.println();

        // pencarian (linear dan binary)
        int cari = 30;
        System.out.println("Pencarian " + cari + " dalam Array (linear): " + hasilCari(arr.linearSearch(cari)));
        System.out.println("Pencarian " + cari + " dalam Array (binary): " + hasilCari(arr.binarySearch(cari)));
        System.out.println("Pencarian " + cari + " dalam ArrayList (linear): " + hasilCari(list.linearSearch(cari)));
        System.out.println("Pencarian " + cari + " dalam ArrayList (binary): " + hasilCari(list.binarySearch(cari)));
        System.out.println("Pencarian 35 dalam Array: " + hasilCari(arr.linearSearch(35)));
        System.out.println();

        // penyisipan (data tetap terurut)
        arr.insertSorted(25);
        list.insertSorted(25);
        System.out.print("Array setelah penyisipan elemen 25: ");
        arr.traversal();
        System.out.print("ArrayList setelah penyisipan elemen 25: ");
        list.traversal();
        System.out.println();

        // penghapusan
        arr.delete(40);
        list.remove(40);
        System.out.print("Array setelah penghapusan elemen 40: ");
        arr.traversal();
        System.out.print("ArrayList setelah penghapusan elemen 40: ");
        list.traversal();
        System.out.println();

        // khusus ArrayList: tambah di akhir lalu sort
        list.add(5);
        list.add(45);
        list.add(15);
        System.out.print("ArrayList setelah add 5, 45, 15: ");
        list.traversal();
        list.sort();
        System.out.print("ArrayList setelah diurutkan: ");
        list.traversal();
        System.out.println();

    }

    private static String hasilCari(int idx) {
        return idx == -1 ? "Tidak ditemukan" : "Ditemukan di indeks " + idx;
    }
}
