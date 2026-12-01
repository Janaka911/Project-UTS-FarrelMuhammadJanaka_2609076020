import java.util.Scanner;

public class KalkulatorNilai {
    // bobot: tugas 30%, UTS 30%, UAS 40%
    static double hitung(double tugas, double uts, double uas) {
        return tugas * 0.3 + uts * 0.3 + uas * 0.4;
    }

    // shortcut: skala huruf umum, sesuaikan jika kampus punya skala sendiri
    static String grade(double n) {
        if (n >= 85) return "A";
        if (n >= 70) return "B";
        if (n >= 55) return "C";
        if (n >= 40) return "D";
        return "E";
    }

    static double baca(Scanner in, String label) {
        while (true) {
            System.out.print(label + " (0-100): ");
            if (in.hasNextDouble()) {
                double v = in.nextDouble();
                if (v >= 0 && v <= 100) return v;
            } else {
                in.next(); // buang input yang bukan angka
            }
            System.out.println("Input tidak valid, ulangi.");
        }
    }

    public static void main(String[] args) {
        if (args.length > 0 && args[0].equals("test")) {
            if (Math.abs(hitung(80, 70, 90) - 81.0) > 1e-9) throw new AssertionError("hitung");
            if (!grade(85).equals("A") || !grade(39.9).equals("E")) throw new AssertionError("grade");
            System.out.println("Test lulus.");
            return;
        }

        Scanner in = new Scanner(System.in);
        System.out.print("Nama mahasiswa: ");
        String nama = in.nextLine();
        double tugas = baca(in, "Nilai Tugas");
        double uts = baca(in, "Nilai UTS");
        double uas = baca(in, "Nilai UAS");

        double akhir = hitung(tugas, uts, uas);
        System.out.printf("%nNama        : %s%nNilai Akhir : %.2f%nGrade       : %s%nStatus      : %s%n",
                nama, akhir, grade(akhir), akhir >= 55 ? "LULUS" : "TIDAK LULUS");
    }
}