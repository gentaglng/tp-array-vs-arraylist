import java.util.ArrayList;
import java.util.Collections;

// class untuk operasi dasar pada ArrayList
// ukurannya dinamis jadi tidak perlu bikin array baru sendiri seperti di ArrayOperations
public class ArrayListOperations {

    private ArrayList<Integer> list;

    // constructor untuk membuat ArrayList kosong
    public ArrayListOperations() {
        list = new ArrayList<>();
    }

    // constructor yang langsung mengisi ArrayList dari array int
    public ArrayListOperations(int[] data) {
        list = new ArrayList<>(data.length);
        for (int x : data) {
            list.add(x);
        }
    }

    // mengembalikan ArrayList yang dipakai
    public ArrayList<Integer> getList() {
        return list;
    }

    // mengembalikan jumlah elemen ArrayList
    public int size() {
        return list.size();
    }

    // traversal: menampilkan isi ArrayList
    public void traversal() {
        System.out.println(list);
    }

    // traversal tanpa print, untuk pengukuran waktu
    public long traversalSum() {
        long total = 0;
        for (int i = 0; i < list.size(); i++) {
            total += list.get(i); // Integer diubah jadi int dulu (unboxing)
        }
        return total;
    }

    // menambahkan elemen di akhir list
    public void add(int value) {
        list.add(value);
    }

    // menambahkan elemen di posisi tertentu
    public void add(int index, int value) {
        if (index < 0 || index > list.size()) {
            System.out.println("Index " + index + " tidak valid");
            return;
        }
        list.add(index, value);
    }

    // menyisipkan ke list yang sudah terurut supaya tetap urut
    public void insertSorted(int value) {
        int pos = 0;
        while (pos < list.size() && list.get(pos) < value) {
            pos++;
        }
        list.add(pos, value);
    }

    // menghapus berdasarkan nilai
    // pakai Integer.valueOf supaya angkanya tidak dianggap index
    public boolean remove(int value) {
        return list.remove(Integer.valueOf(value));
    }

    // menghapus berdasarkan indeks
    public void removeAt(int index) {
        if (index < 0 || index >= list.size()) {
            System.out.println("Index " + index + " tidak valid");
            return;
        }
        list.remove(index);
    }

    // linear search manual, O(n)
    public int linearSearch(int target) {
        for (int i = 0; i < list.size(); i++) {
            if (list.get(i) == target) {
                return i;
            }
        }
        return -1;
    }

    // binary search pakai bawaan Collections, list harus sudah terurut
    public int binarySearch(int target) {
        int idx = Collections.binarySearch(list, target);
        return idx >= 0 ? idx : -1;
    }

    // mengurutkan ArrayList secara ascending
    public void sort() {
        Collections.sort(list);
    }
}
