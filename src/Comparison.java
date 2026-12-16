import java.util.ArrayList;
import java.util.Arrays;
import java.util.Random;

// class untuk membandingkan waktu eksekusi array dan arraylist
// tiap operasi diulang sebanyak TRIALS lalu diambil rata-ratanya, karena kalau cuma sekali hasilnya beda-beda terus
public class Comparison {

    private static final int[] SIZES = { 100, 1000, 10000, 100000 };
    private static final int TRIALS = 50;

    private final Random random = new Random(42); // seed tetap supaya hasil bisa diulang

    // untuk menampung hasil operasi supaya tidak dianggap kode yang tidak terpakai oleh java
    private long dummy = 0;

    // membuat data acak berukuran n
    private int[] generateData(int n) {
        int[] arr = new int[n];
        for (int i = 0; i < n; i++) {
            arr[i] = random.nextInt(n * 10);
        }
        return arr;
    }

    // semua method time... mengembalikan rata-rata waktu dalam nanodetik

    private double timeTraversalArray(int[] sorted) {
        ArrayOperations op = new ArrayOperations(sorted);
        long total = 0;
        for (int t = 0; t < TRIALS; t++) {
            long start = System.nanoTime();
            dummy += op.traversalSum();
            total += System.nanoTime() - start;
        }
        return (double) total / TRIALS;
    }

    private double timeTraversalList(int[] sorted) {
        ArrayListOperations op = new ArrayListOperations(sorted);
        long total = 0;
        for (int t = 0; t < TRIALS; t++) {
            long start = System.nanoTime();
            dummy += op.traversalSum();
            total += System.nanoTime() - start;
        }
        return (double) total / TRIALS;
    }

    // linear search memakai nilai yang tidak ada di data (worst case, cek semua elemen)
    private double timeLinearArray(int[] sorted) {
        ArrayOperations op = new ArrayOperations(sorted);
        int target = -1;
        long total = 0;
        for (int t = 0; t < TRIALS; t++) {
            long start = System.nanoTime();
            dummy += op.linearSearch(target);
            total += System.nanoTime() - start;
        }
        return (double) total / TRIALS;
    }

    private double timeLinearList(int[] sorted) {
        ArrayListOperations op = new ArrayListOperations(sorted);
        int target = -1;
        long total = 0;
        for (int t = 0; t < TRIALS; t++) {
            long start = System.nanoTime();
            dummy += op.linearSearch(target);
            total += System.nanoTime() - start;
        }
        return (double) total / TRIALS;
    }

    // binary search memakai elemen acak yang ada di data
    private double timeBinaryArray(int[] sorted) {
        ArrayOperations op = new ArrayOperations(sorted);
        long total = 0;
        for (int t = 0; t < TRIALS; t++) {
            int target = sorted[random.nextInt(sorted.length)];
            long start = System.nanoTime();
            dummy += op.binarySearch(target);
            total += System.nanoTime() - start;
        }
        return (double) total / TRIALS;
    }

    private double timeBinaryList(int[] sorted) {
        ArrayListOperations op = new ArrayListOperations(sorted);
        long total = 0;
        for (int t = 0; t < TRIALS; t++) {
            int target = sorted[random.nextInt(sorted.length)];
            long start = System.nanoTime();
            dummy += op.binarySearch(target);
            total += System.nanoTime() - start;
        }
        return (double) total / TRIALS;
    }

    // insert di tengah
    private double timeInsertArray(int[] sorted) {
        long total = 0;
        int mid = sorted.length / 2;
        for (int t = 0; t < TRIALS; t++) {
            ArrayOperations op = new ArrayOperations(sorted);
            long start = System.nanoTime();
            op.insert(mid, 12345);
            total += System.nanoTime() - start;
            dummy += op.size();
        }
        return (double) total / TRIALS;
    }

    private double timeInsertList(int[] sorted) {
        long total = 0;
        int mid = sorted.length / 2;
        for (int t = 0; t < TRIALS; t++) {
            ArrayListOperations op = new ArrayListOperations(sorted);
            long start = System.nanoTime();
            op.add(mid, 12345);
            total += System.nanoTime() - start;
            dummy += op.size();
        }
        return (double) total / TRIALS;
    }

    // delete di tengah
    private double timeDeleteArray(int[] sorted) {
        long total = 0;
        int mid = sorted.length / 2;
        for (int t = 0; t < TRIALS; t++) {
            ArrayOperations op = new ArrayOperations(sorted);
            long start = System.nanoTime();
            op.deleteAt(mid);
            total += System.nanoTime() - start;
            dummy += op.size();
        }
        return (double) total / TRIALS;
    }

    private double timeDeleteList(int[] sorted) {
        long total = 0;
        int mid = sorted.length / 2;
        for (int t = 0; t < TRIALS; t++) {
            ArrayListOperations op = new ArrayListOperations(sorted);
            long start = System.nanoTime();
            op.removeAt(mid);
            total += System.nanoTime() - start;
            dummy += op.size();
        }
        return (double) total / TRIALS;
    }

    // sort pada data acak (belum terurut)
    private double timeSortArray(int[] unsorted) {
        long total = 0;
        for (int t = 0; t < TRIALS; t++) {
            ArrayOperations op = new ArrayOperations(unsorted);
            long start = System.nanoTime();
            op.sort();
            total += System.nanoTime() - start;
            dummy += op.getData()[0];
        }
        return (double) total / TRIALS;
    }

    private double timeSortList(int[] unsorted) {
        long total = 0;
        for (int t = 0; t < TRIALS; t++) {
            ArrayListOperations op = new ArrayListOperations(unsorted);
            long start = System.nanoTime();
            op.sort();
            total += System.nanoTime() - start;
            dummy += op.getList().get(0);
        }
        return (double) total / TRIALS;
    }

    // menjalankan semua operasi untuk satu ukuran data, hasil dalam ns
    // urutannya traversal, linear, binary, insert, delete, sort
    private double[][] runOneSize(int n) {
        int[] unsorted = generateData(n);
        int[] sorted = unsorted.clone();
        Arrays.sort(sorted);

        return new double[][] {
                { timeTraversalArray(sorted), timeTraversalList(sorted) },
                { timeLinearArray(sorted), timeLinearList(sorted) },
                { timeBinaryArray(sorted), timeBinaryList(sorted) },
                { timeInsertArray(sorted), timeInsertList(sorted) },
                { timeDeleteArray(sorted), timeDeleteList(sorted) },
                { timeSortArray(unsorted), timeSortList(unsorted) }
        };
    }

    public void run() {
        String[] namaOperasi = { "Traversal", "Linear Search", "Binary Search",
                "Insert (tengah)", "Delete (tengah)", "Sort" };

        // dijalankan dulu beberapa kali tanpa ditampilkan (warm up), karena run pertama biasanya lebih lambat
        System.out.println("Warm up JVM dulu...");
        for (int i = 0; i < 3; i++) {
            for (int n : SIZES) {
                runOneSize(n);
            }
        }

        System.out.println();
        System.out.println("===== PERBANDINGAN WAKTU EKSEKUSI ARRAY vs ARRAYLIST =====");
        System.out.println("(rata-rata dari " + TRIALS + " kali percobaan, satuan ms)");

        for (int n : SIZES) {
            double[][] hasil = runOneSize(n);

            System.out.println();
            System.out.println("Jumlah data: " + n + " elemen");
            String garis = "+-----------------+---------------+----------------+-------------+";
            System.out.println(garis);
            System.out.printf("| %-15s | %13s | %14s | %-11s |%n", "Operasi", "Array (ms)", "ArrayList (ms)", "Lebih cepat");
            System.out.println(garis);
            for (int i = 0; i < namaOperasi.length; i++) {
                double a = hasil[i][0] / 1000000.0;
                double l = hasil[i][1] / 1000000.0;
                String cepat = a <= l ? "Array" : "ArrayList";
                System.out.printf("| %-15s | %13.4f | %14.4f | %-11s |%n", namaOperasi[i], a, l, cepat);
            }
            System.out.println(garis);
        }

        // supaya variabel dummy tetap terpakai
        if (dummy == 42) {
            System.out.println();
        }
    }
}
