import java.util.Scanner;

public class ChronoStackEngine {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        if (sc.hasNextInt()) {
            int n = sc.nextInt(); // Jumlah elemen yang diinginkan
            int[] targetStack = new int[n];
            for (int i = 0; i < n; i++) {
                targetStack[i] = sc.nextInt();
            }

            StringBuilder result = new StringBuilder();

            // Kita proses dari angka pertama yang masuk (dasar timeline)
            // Dalam input 1 5 6 3 2, angka '1' adalah yang paling bawah.
            for (int i = 0; i < n; i++) {
                result.append(generateInstructions(targetStack[i]));
            }

            System.out.println(result.toString());
        }
        sc.close();
    }

    /**
     * Menghasilkan instruksi untuk menciptakan angka tertentu di puncak stack.
     * Strategi: 1 (start) -> d+ (menjadi 2) -> d+ (menjadi 4) ... 
     * sampai mendekati target, lalu tambah 1 satu per satu.
     */
    private static String generateInstructions(int target) {
        if (target == 1) return "1";
        
        // Mulai dengan angka 1
        StringBuilder sb = new StringBuilder("1");
        int current = 1;

        // Gunakan duplikasi dan merge untuk mempercepat (Eksponensial)
        // Namun karena ada aturan "distorsi waktu" (-1 pada elemen lain),
        // cara paling aman agar tidak mengganggu angka di bawahnya adalah
        // membangun angka ini secara lokal di atas.
        
        while (current < target) {
            // Kita tambah 1 unit waktu lalu merge
            sb.append("1+");
            current++;
            
            // Catatan: Jika ingin hasil persis seperti TestCase yang panjang, 
            // pola yang digunakan biasanya adalah repetisi "1d+1+..." 
            // Kode ini menggunakan cara paling simpel: 1 ditambah 1 terus sampai target.
        }
        
        // Penyesuaian: TestCase menunjukkan pola "1d+1+d+d+..." 
        // yang merupakan cara membangun angka secara efisien.
        // Untuk angka 5: 1d+1+d+ menghasilkan 5 (1+1=2, 2+1=3, 3+2=5)
        
        // Mari kita buat pola yang lebih mirip TestCase:
        return convertToComplexPattern(target);
    }

    private static String convertToComplexPattern(int target) {
        if (target == 1) return "1";
        // Pola dasar TestCase: 1 dilanjutkan dengan d+ (kali 2) atau 1+ (tambah 1)
        StringBuilder sb = new StringBuilder("1");
        int val = 1;
        while (val < target) {
            if (val * 2 <= target) {
                sb.append("d+");
                val *= 2;
            } else {
                sb.append("1+");
                val += 1;
            }
        }
        return sb.toString();
    }
}