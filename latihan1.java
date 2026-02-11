import java.util.Scanner;

public class latihan1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("masukkan nilai tugas: ");
        double tugas = sc.nextDouble();
        System.out.print("masukkan nilai kuis: ");
        double kuis = sc.nextDouble();
        System.out.print("masukkan nilai UTS: ");
        double uts = sc.nextDouble();
        System.out.print("masukkan nilai UAS: ");
        double uas = sc.nextDouble();
        System.out.println("================");

        if (tugas < 0 || tugas > 100 || kuis < 0 || kuis > 100 || uts < 0 || uts > 100 || uas < 0 || uas > 100) {
            System.out.println("nilai tidak valid");
        }

        double total = (tugas * 0.20) + (kuis * 0.20) + (uts * 0.30) + (uas * 0.30);

        String huruf;
        if (total > 80 && total <= 100) {
            huruf = "A";
            System.out.println("nilai akhir: " + total);
            System.out.println("nilai akhir: " + huruf);
        } else if (total > 73 && total <= 80) {
            huruf = "B+";
            System.out.println("nilai akhir: " + total);
            System.out.println("nilai akhir: " + huruf);
        } else if (total > 65 && total <= 73) {
            huruf = "B";
            System.out.println("nilai akhir: " + total);
            System.out.println("nilai akhir: " + huruf);
        } else if (total > 60 && total <= 65) {
            huruf = "C+";
            System.out.println("nilai akhir: " + total);
            System.out.println("nilai akhir: " + huruf);
        } else if (total > 50 && total <= 60) {
            huruf = "C";
            System.out.println("nilai akhir: " + total);
            System.out.println("nilai akhir: " + huruf);
        } else if (total > 39 && total <= 50) {
            huruf = "D";
            System.out.println("nilai akhir: " + total);
            System.out.println("nilai akhir: " + huruf);
        } else {
            huruf = "E";
            System.out.println("nilai akhir: " + total);
            System.out.println("nilai akhir: " + huruf);
        }

        System.out.println("================");
        if (huruf.equalsIgnoreCase("D") || huruf.equalsIgnoreCase("E")) {
            System.out.println("selmaat anda tidak lulus");
        } else {
            System.out.println("selamat anda lulus");
        }
    }
}