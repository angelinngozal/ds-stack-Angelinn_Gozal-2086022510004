import java.util.ArrayList;
import java.util.Collections;
import java.util.Scanner;

public class CheatBusterSecurity {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        // Membaca input dalam satu baris (misal: 42 9 17 63 28 5 74)
        if (sc.hasNextLine()) {
            String inputLine = sc.nextLine();
            
            // Memecah teks menjadi potongan angka berdasarkan spasi
            String[] parts = inputLine.split("\\s+");
            ArrayList<Integer> secretCode = new ArrayList<>();
            
            for (String part : parts) {
                // Konversi teks ke angka dan masukkan ke daftar
                secretCode.add(Integer.parseInt(part));
            }
            
            // Proses 'Stacking Formation Injection': 
            // Mengurutkan angka (angka kecil masuk duluan)
            Collections.sort(secretCode);
            
            // Mencetak hasil akhir sebagai kode rahasia pemulihan sistem
            for (int i = 0; i < secretCode.size(); i++) {
                System.out.print(secretCode.get(i) + (i == secretCode.size() - 1 ? "" : " "));
            }
            System.out.println(); // Baris baru di akhir
        }
        
        sc.close();
    }
}
