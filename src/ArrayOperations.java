import java.util.Arrays;

// class untuk operasi dasar pada array int
// ukuran array tidak bisa diubah, jadi insert dan delete dilakukan dengan bikin array baru lalu copy isinya
public class ArrayOperations {

    private int[] data;

    public ArrayOperations(int[] data) {
        // di-clone supaya array asli dari luar tidak ikut berubah
        this.data = data.clone();
    }

    public int[] getData() {
        return data;
    }

    public int size() {
        return data.length;
    }

    // traversal: menampilkan seluruh isi array ke layar
    public void traversal() {
        System.out.println(Arrays.toString(data));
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

    // mengurutkan array (ascending), dipakai sebelum binary search
    public void sort() {
        Arrays.sort(data);
    }
}
