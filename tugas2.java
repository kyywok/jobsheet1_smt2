import java.util.Scanner;

public class tugas2 {
    static Scanner input = new Scanner(System.in);

    public static void main(String[] args) {
        System.out.print("Masukkan jumlah jadwal kuliah (n): ");
        int n = input.nextInt();
        input.nextLine();
        String[][] jadwal = new String[n][4];
        inputData(jadwal);
        System.out.println("\n--- Seluruh Jadwal Kuliah ---");
        tampilkanSemua(jadwal);

        System.out.print("\nMasukkan Hari yang ingin dicari: ");
        String cariHari = input.nextLine();
        tampilkanBerdasarkanHari(jadwal, cariHari);

        System.out.print("\nMasukkan Nama Matkul yang ingin dicari: ");
        String cariMatkul = input.nextLine();
        tampilkanBerdasarkanMatkul(jadwal, cariMatkul);
    }

    static void inputData(String[][] jadwal) {
        for (int i = 0; i < jadwal.length; i++) {
            System.out.println("\nInput Jadwal ke-" + (i + 1));
            System.out.print("Nama Mata Kuliah: ");
            jadwal[i][0] = input.nextLine();
            System.out.print("Ruang           : ");
            jadwal[i][1] = input.nextLine();
            System.out.print("Hari            : ");
            jadwal[i][2] = input.nextLine();
            System.out.print("Jam (contoh 08.00-10.00): ");
            jadwal[i][3] = input.nextLine();
        }
    }

    static void tampilkanSemua(String[][] jadwal) {
        System.out.println("-------------------------------------");
        System.out.println("No\tMatkul\t\tRuang\t\tHari\t\tJam");
        System.out.println("-------------------------------------");
        for (int i = 0; i < jadwal.length; i++) {
            System.out.println(
                    (i + 1) + "\t" + jadwal[i][0] + "\t" + jadwal[i][1] + "\t" + jadwal[i][2] + "\t" + jadwal[i][3]);
        }
    }

    static void tampilkanBerdasarkanHari(String[][] jadwal, String hari) {
        System.out.println("\nJadwal pada hari: " + hari);
        boolean ketemu = false;
        for (int i = 0; i < jadwal.length; i++) {
            if (jadwal[i][2].equalsIgnoreCase(hari)) {
                System.out.println("- " + jadwal[i][0] + " (" + jadwal[i][3] + ") di " + jadwal[i][1]);
                ketemu = true;
            }
        }
        if (!ketemu)
            System.out.println("Tidak ada jadwal pada hari tersebut.");
    }

    static void tampilkanBerdasarkanMatkul(String[][] jadwal, String matkul) {
        System.out.println("\nPencarian Mata Kuliah: " + matkul);
        boolean ketemu = false;
        for (int i = 0; i < jadwal.length; i++) {
            if (jadwal[i][0].equalsIgnoreCase(matkul)) {
                System.out.println("Ditemukan: " + jadwal[i][0] + " | Hari: " + jadwal[i][2] + " | Jam: " + jadwal[i][3]
                        + " | Ruang: " + jadwal[i][1]);
                ketemu = true;
            }
        }
        if (!ketemu)
            System.out.println("Mata kuliah tidak ditemukan.");
    }
}