import java.util.Scanner;

public class TigaLoop {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Batas deret (n) : ");
        int n = input.nextInt();

        System.out.println();
        System.out.println("===== SATU DERET, TIGA LOOP =====");

        // ---------- Bagian 1: satu deret, tiga loop ----------

        // for: kondisi dicek SEBELUM badan loop
        System.out.print("for      : ");
        for (int i = 1; i <= n; i++) {
            System.out.print(i + " ");
        }
        System.out.println();

        // while: kondisi juga dicek SEBELUM badan loop
        System.out.print("while    : ");
        int j = 1;
        while (j <= n) {
            System.out.print(j + " ");
            j++;
        }
        System.out.println();

        // do-while: kondisi dicek SESUDAH badan loop
        System.out.print("do-while : ");
        int k = 1;
        do {
            System.out.print(k + " ");
            k++;
        } while (k <= n);
        System.out.println();

        // ---------- Bagian 2: bukti meleset satu (off-by-one) ----------

        int kurang = 0;
        for (int i = 1; i < n; i++) {
            kurang++;
        }

        int kurangSama = 0;
        for (int i = 1; i <= n; i++) {
            kurangSama++;
        }

        System.out.println();
        System.out.println("i <  n berputar : " + kurang + " kali");
        System.out.println("i <= n berputar : " + kurangSama + " kali");

        // ---------- Bagian 3: saringan dengan continue dan break ----------

        // Angka 1-10 sengaja tetap, tidak ikut n
        int tercetak = 0;
        System.out.print("Disaring : ");
        for (int i = 1; i <= 10; i++) {
            if (i % 2 == 0) {
                continue;   // angka genap dilewati
            }
            if (i > 7) {
                break;      // berhenti total
            }
            System.out.print(i + " ");
            tercetak++;     // dihitung hanya jika baris cetak tercapai
        }
        System.out.println();
        System.out.println("Sampai println  : " + tercetak + " kali");

        input.close();
    }
}

/*
 * ========== KELUARAN 1 (n = 5) ==========
 * Batas deret (n) : 5
 *
 * ===== SATU DERET, TIGA LOOP =====
 * for      : 1 2 3 4 5
 * while    : 1 2 3 4 5
 * do-while : 1 2 3 4 5
 *
 * i <  n berputar : 4 kali
 * i <= n berputar : 5 kali
 * Disaring : 1 3 5 7
 * Sampai println  : 4 kali
 *
 * ========== KELUARAN 2 (n = 0) ==========
 * Batas deret (n) : 0
 *
 * ===== SATU DERET, TIGA LOOP =====
 * for      :
 * while    :
 * do-while : 1
 *
 * i <  n berputar : 0 kali
 * i <= n berputar : 0 kali
 * Disaring : 1 3 5 7
 * Sampai println  : 4 kali
 *
 * ========== KENAPA HASILNYA BEDA SAAT n = 0? ==========
 * for dan while mengecek 1 <= 0 lebih dulu. Hasilnya false, sehingga
 * badan loop tidak pernah dijalankan dan barisnya kosong.
 * do-while menjalankan badan loop dulu (mencetak 1), baru mengecek
 * 2 <= 0, yang hasilnya false.
 *
 * Kesimpulan: do-while mengecek kondisinya sesudah badan loop dijalankan,
 * jadi badannya pasti jalan minimal sekali.
 *
 * ========== KENAPA LOOP TIDAK BERHENTI DI i = 8? ==========
 * Saat i = 8, pengecekan pertama (i % 2 == 0) bernilai true sehingga
 * continue dijalankan. continue langsung melompat ke i++, jadi baris
 * if (i > 7) tidak pernah diperiksa untuk i = 8.
 * Loop baru berhenti saat i = 9: ganjil (lolos continue) dan 9 > 7,
 * sehingga break dijalankan.
 */
