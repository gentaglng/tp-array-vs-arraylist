import java.util.Arrays;

// class untuk operasi dasar pada array int
// ukuran array tidak bisa diubah, jadi insert dan delete dilakukan dengan bikin array baru lalu copy isinya
public class ArrayOperations {

    private int[] data;

    // constructor, data dari luar disalin ke array milik class ini
    public ArrayOperations(int[] data) {
        // di-clone supaya array asli dari luar tidak ikut berubah
        this.data = data.clone();
    }

    // mengembalikan isi array saat ini
    public int[] getData() {
        return data;
    }

    // mengembalikan jumlah elemen array
    public int size() {
        return data.length;
    }

    // traversal: menampilkan seluruh isi array ke layar
    public void traversal() {
        System.out.println(Arrays.toString(data));
    }

    // traversal tanpa print, dipakai di class Comparison supaya waktu print tidak ikut terhitung
    public long traversalSum() {
        long total = 0;
        for (int i = 0; i < data.length; i++) {
            total += data[i];
        }
        return total;
    }

    // linear search: cek satu per satu dari depan, O(n)
    // return indeks kalau ketemu, -1 kalau tidak ada
    public int linearSearch(int target) {
        for (int i = 0; i < data.length; i++) {
            if (data[i] == target) {
                return i;
            }
        }
        return -1;
    }

    // binary search: array harus sudah terurut, O(log n)
    public int binarySearch(int target) {
        int low = 0;
        int high = data.length - 1;

        while (low <= high) {
            int mid = low + (high - low) / 2; // biar tidak overflow kalau low+high besar
            if (data[mid] == target) {
                return mid;
            } else if (data[mid] < target) {
                low = mid + 1;
            } else {
                high = mid - 1;
            }
        }
        return -1;
    }

    // menyisipkan value di posisi index tertentu, elemen setelahnya digeser ke kanan
    public void insert(int index, int value) {
        if (index < 0 || index > data.length) {
            System.out.println("Index " + index + " tidak valid");
            return;
        }
        int[] baru = new int[data.length + 1];
        System.arraycopy(data, 0, baru, 0, index); // copy bagian kiri
        baru[index] = value;
        System.arraycopy(data, index, baru, index + 1, data.length - index); // copy bagian kanan, geser 1
        data = baru;
    }

    // menyisipkan value ke array terurut supaya hasilnya tetap urut
    public void insertSorted(int value) {
        int pos = 0;
        while (pos < data.length && data[pos] < value) {
            pos++;
        }
        insert(pos, value);
    }

    // menghapus elemen di posisi index, elemen setelahnya digeser ke kiri
    public void deleteAt(int index) {
        if (index < 0 || index >= data.length) {
            System.out.println("Index " + index + " tidak valid");
            return;
        }
        int[] baru = new int[data.length - 1];
        System.arraycopy(data, 0, baru, 0, index);
        System.arraycopy(data, index + 1, baru, index, data.length - index - 1);
        data = baru;
    }

    // menghapus nilai tertentu, return false kalau nilainya tidak ada
    public boolean delete(int value) {
        int idx = linearSearch(value);
        if (idx == -1) {
            return false;
        }
        deleteAt(idx);
        return true;
    }

    // mengurutkan array (ascending), dipakai sebelum binary search
    public void sort() {
        Arrays.sort(data);
    }
}
