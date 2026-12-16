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

    // mengurutkan array (ascending), dipakai sebelum binary search
    public void sort() {
        Arrays.sort(data);
    }
}
