public class latihan4 {
    static int[][] stock = {
            { 10, 5, 15, 7 },
            { 6, 11, 9, 12 },
            { 2, 10, 10, 5 },
            { 5, 7, 12, 9 }
    };
    static int[] harga = { 75000, 50000, 60000, 10000 };

    static void tampilkanPendapatan() {
        for (int i = 0; i < stock.length; i++) {
            int pendapatan = 0;
            for (int j = 0; j < stock[i].length; j++) {
                pendapatan += (stock[i][j] * harga[j]);
            }

            String status = (pendapatan > 1500000) ? "Sangat Baik" : "Perlu Evaluasi";

            System.out.printf("RoyalGarden %d : Rp %,d (%s)\n", (i + 1), pendapatan, status);
        }
    }

    public static void main(String[] args) {
        System.out.println("=== PENDAPATAN CABANG ROYAL GARDEN ===");
        tampilkanPendapatan();
    }
}