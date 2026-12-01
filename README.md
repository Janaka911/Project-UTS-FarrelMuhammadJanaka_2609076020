# Project-UTS-FarrelMuhammadJanaka_2609076020

---

# Kalkulator Nilai Mahasiswa (Java)

Program konsol berbasis Java untuk menghitung nilai akhir mahasiswa dari tiga komponen penilaian (Tugas, UTS, dan UAS), kemudian menentukan grade huruf dan status kelulusan secara otomatis.

## Daftar Isi

1. [Latar Belakang](#latar-belakang)
2. [Ketentuan Penilaian](#ketentuan-penilaian)
3. [Cara Menjalankan](#cara-menjalankan)
4. [Algoritma](#algoritma)
5. [Flowchart](#flowchart)
6. [Penjelasan Kode](#penjelasan-kode)
7. [Contoh Output](#contoh-output)
8. [Catatan dan Batasan](#catatan-dan-batasan)

---

## Latar Belakang

### Permasalahan

Dalam kegiatan perkuliahan, nilai akhir seorang mahasiswa tidak ditentukan oleh satu ujian saja. Nilai akhir merupakan gabungan dari beberapa komponen penilaian, misalnya nilai tugas, Ujian Tengah Semester (UTS), dan Ujian Akhir Semester (UAS). Setiap komponen biasanya memiliki bobot yang berbeda. UAS, misalnya, umumnya diberi bobot lebih besar daripada tugas karena cakupan materinya lebih luas.

Jika perhitungan dilakukan secara manual, ada beberapa masalah yang sering muncul:

1. **Kesalahan hitung.** Mengalikan nilai dengan bobot persentase lalu menjumlahkannya mudah salah, apalagi jika dilakukan berulang untuk banyak mahasiswa.
2. **Penentuan grade tidak konsisten.** Batas nilai untuk grade A, B, C, D, dan E harus diingat atau dibuka kembali setiap kali menghitung, sehingga rawan keliru di sekitar batas nilai (misalnya nilai 84,9 dan 85).
3. **Input tidak terkontrol.** Pada perhitungan manual atau program sederhana, nilai yang tidak masuk akal (negatif, lebih dari 100, atau bukan angka) bisa ikut terhitung dan menghasilkan nilai akhir yang menyesatkan.
4. **Memakan waktu.** Menghitung satu per satu dengan kalkulator tidak efisien dan sulit diperiksa ulang.

### Solusi

Program ini dibuat untuk mengotomatiskan seluruh proses tersebut. Pengguna cukup memasukkan nama mahasiswa dan tiga nilai komponen. Program kemudian:

- memvalidasi bahwa setiap nilai berupa angka dalam rentang 0 sampai 100,
- menghitung nilai akhir dengan rumus berbobot,
- menentukan grade huruf berdasarkan skala yang sudah ditetapkan,
- menentukan status LULUS atau TIDAK LULUS,
- menampilkan hasilnya dalam format yang rapi.

### Tujuan

1. Membuat program Java yang dapat menghitung nilai akhir mahasiswa secara otomatis dan akurat.
2. Menerapkan konsep dasar pemrograman Java, yaitu method, percabangan (`if`), perulangan (`while`), input dari pengguna (`Scanner`), validasi input, dan format output (`printf`).
3. Menyediakan dokumentasi yang jelas berupa algoritma, flowchart, dan penjelasan kode sehingga program mudah dipahami dan dikembangkan.

### Manfaat

- **Bagi mahasiswa:** dapat memperkirakan nilai akhir dan grade dari nilai yang sudah atau akan diperoleh.
- **Bagi dosen atau asisten:** menjadi dasar yang bisa dikembangkan menjadi alat bantu rekap nilai.
- **Bagi pembelajaran pemrograman:** contoh program kecil yang lengkap, mencakup input, proses, validasi, dan output.

### Ruang Lingkup

Program menghitung nilai untuk **satu mahasiswa dalam satu kali jalan** dengan **tiga komponen** (Tugas, UTS, UAS). Program tidak menyimpan data ke file atau database dan tidak menghitung IPK. Batasan ini sengaja dipilih agar program tetap sederhana dan fokus pada logika inti perhitungan nilai.

---

## Ketentuan Penilaian

Bobot dan skala berikut adalah asumsi umum dan dapat disesuaikan dengan ketentuan dosen atau kampus.

**Bobot komponen**

| Komponen | Bobot |
|----------|-------|
| Tugas    | 30%   |
| UTS      | 30%   |
| UAS      | 40%   |

**Rumus nilai akhir**

```
Nilai Akhir = (Tugas × 0,3) + (UTS × 0,3) + (UAS × 0,4)
```

**Skala grade**

| Nilai Akhir | Grade |
|-------------|-------|
| ≥ 85        | A     |
| ≥ 70 dan < 85 | B   |
| ≥ 55 dan < 70 | C   |
| ≥ 40 dan < 55 | D   |
| < 40        | E     |

**Status kelulusan:** LULUS jika nilai akhir ≥ 55, selain itu TIDAK LULUS.

---

## Cara Menjalankan

Pastikan JDK sudah terpasang (`javac -version`), lalu jalankan dari folder tempat file disimpan:

```
javac KalkulatorNilai.java
java KalkulatorNilai
java KalkulatorNilai test   # uji cepat rumus dan grade
```

---

## Algoritma

1. Mulai.
2. Jika program dijalankan dengan argumen `test`, jalankan uji rumus dan grade, tampilkan hasilnya, lalu selesai.
3. Baca nama mahasiswa.
4. Baca nilai Tugas, UTS, dan UAS satu per satu lewat fungsi `baca`:
   1. Tampilkan permintaan input.
   2. Jika input bukan angka, buang input tersebut lalu ulangi dari langkah 4.1.
   3. Jika angka berada di luar rentang 0-100, tampilkan pesan error lalu ulangi dari langkah 4.1.
   4. Jika valid, kembalikan nilainya.
5. Hitung nilai akhir: `akhir = tugas × 0.3 + uts × 0.3 + uas × 0.4`.
6. Tentukan grade lewat fungsi `grade` (A/B/C/D/E sesuai tabel).
7. Tentukan status: LULUS jika `akhir ≥ 55`, selain itu TIDAK LULUS.
8. Tampilkan nama, nilai akhir (2 desimal), grade, dan status.
9. Selesai.

---

## Flowchart

```mermaid
flowchart TD
    A([Mulai]) --> B{Argumen<br/>"test"?}
    B -- Ya --> T[Jalankan uji rumus & grade]
    T --> Z([Selesai])
    B -- Tidak --> C[/Input nama mahasiswa/]
    C --> D[/Input nilai Tugas/]
    D --> V1{Angka<br/>0-100?}
    V1 -- Tidak --> E1[Tampilkan pesan error] --> D
    V1 -- Ya --> F[/Input nilai UTS/]
    F --> V2{Angka<br/>0-100?}
    V2 -- Tidak --> E2[Tampilkan pesan error] --> F
    V2 -- Ya --> G[/Input nilai UAS/]
    G --> V3{Angka<br/>0-100?}
    V3 -- Tidak --> E3[Tampilkan pesan error] --> G
    V3 -- Ya --> H["Hitung nilai akhir<br/>tugas×0.3 + uts×0.3 + uas×0.4"]
    H --> I[Tentukan grade A/B/C/D/E]
    I --> J{Nilai akhir<br/>≥ 55?}
    J -- Ya --> K[Status = LULUS]
    J -- Tidak --> L[Status = TIDAK LULUS]
    K --> M[/Tampilkan nama, nilai akhir, grade, status/]
    L --> M
    M --> Z
```

---

## Penjelasan Kode

Program terdiri dari satu kelas `KalkulatorNilai` dengan empat method: `hitung`, `grade`, `baca`, dan `main`.

### 1. Import dan Deklarasi Kelas

```java
import java.util.Scanner;

public class KalkulatorNilai {
```

- `import java.util.Scanner;` memasukkan kelas `Scanner` dari pustaka standar Java. `Scanner` dipakai untuk membaca input yang diketik pengguna di konsol.
- `public class KalkulatorNilai` mendeklarasikan kelas utama. Nama kelas harus sama persis dengan nama file (`KalkulatorNilai.java`), termasuk huruf besar dan kecilnya.

### 2. Method `hitung`: Menghitung Nilai Akhir

```java
// bobot: tugas 30%, UTS 30%, UAS 40%
static double hitung(double tugas, double uts, double uas) {
    return tugas * 0.3 + uts * 0.3 + uas * 0.4;
}
```

- `static` berarti method dapat dipanggil langsung dari `main` tanpa membuat objek.
- `double` dipakai sebagai tipe data karena nilai bisa berkoma (misalnya 85,5) dan hasil perkalian dengan bobot pasti berbentuk desimal.
- Tiga parameter (`tugas`, `uts`, `uas`) adalah nilai masing-masing komponen.
- Baris `return` mengalikan setiap nilai dengan bobotnya (30%, 30%, 40% ditulis sebagai 0.3, 0.3, 0.4), menjumlahkannya, dan mengembalikan hasilnya. Total bobot = 1,0 sehingga nilai akhir tetap berada di rentang 0-100.

Contoh: `hitung(80, 70, 90)` = 24 + 21 + 36 = **81**.

### 3. Method `grade`: Menentukan Grade Huruf

```java
// shortcut: skala huruf umum, sesuaikan jika kampus punya skala sendiri
static String grade(double n) {
    if (n >= 85) return "A";
    if (n >= 70) return "B";
    if (n >= 55) return "C";
    if (n >= 40) return "D";
    return "E";
}
```

- Method menerima nilai akhir `n` dan mengembalikan `String` berisi huruf grade.
- Pengecekan dilakukan **dari batas tertinggi ke terendah**. Begitu satu kondisi terpenuhi, `return` langsung keluar dari method. Karena itu kondisi `n >= 70` tidak perlu ditulis `n >= 70 && n < 85`: jika nilai sudah ≥ 85, method sudah berhenti di baris pertama.
- Baris `return "E"` tanpa `if` menangani semua nilai di bawah 40.
- Komentar `shortcut` mengingatkan bahwa skala ini bersifat umum dan perlu diganti jika kampus memiliki skala sendiri.

### 4. Method `baca`: Membaca dan Memvalidasi Input

```java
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
```

Method ini memastikan hanya nilai yang valid yang diterima.

- Parameter `in` adalah objek `Scanner` yang dipakai bersama dari `main`, sedangkan `label` adalah teks yang ditampilkan (misalnya "Nilai UTS").
- `while (true)` membuat perulangan tanpa batas. Satu-satunya jalan keluar adalah `return v` ketika input valid.
- `in.hasNextDouble()` mengecek apakah input berikutnya berupa angka **tanpa mengambilnya**.
  - Jika **ya**, `in.nextDouble()` mengambil angkanya ke variabel `v`. Jika `v` berada di antara 0 dan 100, nilai dikembalikan dan perulangan berhenti. Jika di luar rentang, program lanjut ke pesan error.
  - Jika **bukan angka** (misalnya "abc"), `in.next()` membuang input tersebut. Tanpa baris ini, `Scanner` akan terus membaca "abc" yang sama dan program terjebak dalam perulangan tak berujung.
- `System.out.println("Input tidak valid, ulangi.")` hanya tercapai jika input salah, karena input valid sudah keluar lewat `return`. Setelah pesan, perulangan kembali ke awal dan meminta input lagi.

### 5. Method `main`: Alur Utama Program

**a. Mode uji (`test`)**

```java
if (args.length > 0 && args[0].equals("test")) {
    if (Math.abs(hitung(80, 70, 90) - 81.0) > 1e-9) throw new AssertionError("hitung");
    if (!grade(85).equals("A") || !grade(39.9).equals("E")) throw new AssertionError("grade");
    System.out.println("Test lulus.");
    return;
}
```

- `args` berisi argumen yang diketik setelah nama program (`java KalkulatorNilai test`). Blok ini hanya berjalan jika argumen pertama adalah `test`.
- Uji pertama memastikan `hitung(80, 70, 90)` menghasilkan 81. Selisih dibandingkan dengan toleransi `1e-9` (0,000000001) karena bilangan desimal `double` bisa memiliki selisih sangat kecil akibat pembulatan komputer, sehingga tidak aman dibandingkan dengan `==`.
- Uji kedua memastikan nilai 85 menghasilkan grade A (batas bawah A) dan 39,9 menghasilkan E (tepat di bawah batas D).
- Jika salah satu uji gagal, `AssertionError` dilempar dan program berhenti dengan pesan kesalahan. Jika lolos, tampil "Test lulus." lalu `return` mengakhiri program sebelum masuk ke input.

**b. Membaca input**

```java
Scanner in = new Scanner(System.in);
System.out.print("Nama mahasiswa: ");
String nama = in.nextLine();
double tugas = baca(in, "Nilai Tugas");
double uts = baca(in, "Nilai UTS");
double uas = baca(in, "Nilai UAS");
```

- `new Scanner(System.in)` membuat pembaca input dari keyboard.
- `in.nextLine()` membaca satu baris penuh sebagai nama, sehingga nama yang mengandung spasi (misalnya "Budi Santoso") tetap terbaca utuh.
- Tiga baris berikutnya memanggil `baca` untuk setiap komponen. Karena validasi sudah ditangani di dalam `baca`, nilai yang sampai ke variabel `tugas`, `uts`, dan `uas` dijamin angka 0-100.

**c. Proses dan output**

```java
double akhir = hitung(tugas, uts, uas);
System.out.printf("%nNama        : %s%nNilai Akhir : %.2f%nGrade       : %s%nStatus      : %s%n",
        nama, akhir, grade(akhir), akhir >= 55 ? "LULUS" : "TIDAK LULUS");
```

- `hitung(...)` menghasilkan nilai akhir dan disimpan di `akhir`.
- `printf` mencetak teks berformat. Arti kode formatnya:
  - `%n` baris baru (aman untuk semua sistem operasi),
  - `%s` menampilkan teks (`String`),
  - `%.2f` menampilkan bilangan desimal dengan 2 angka di belakang koma.
- Urutan argumen setelah teks format harus sama dengan urutan kode format: `nama`, `akhir`, `grade(akhir)`, lalu status.
- `akhir >= 55 ? "LULUS" : "TIDAK LULUS"` adalah operator ternary, bentuk singkat dari `if-else`: jika kondisi benar hasilnya "LULUS", jika salah "TIDAK LULUS".

---

## Contoh Output

**Input valid**

```
Nama mahasiswa: Budi
Nilai Tugas (0-100): 80
Nilai UTS (0-100): 70
Nilai UAS (0-100): 90

Nama        : Budi
Nilai Akhir : 81.00
Grade       : B
Status      : LULUS
```

**Input tidak valid**

```
Nilai Tugas (0-100): 150
Input tidak valid, ulangi.
Nilai Tugas (0-100): abc
Input tidak valid, ulangi.
Nilai Tugas (0-100): 85
```

---

## Catatan dan Batasan

- Program hanya memproses satu mahasiswa per eksekusi dan tidak menyimpan hasil ke file.
- Bobot dan skala grade ditulis langsung di kode. Jika berubah, ubah method `hitung` dan `grade`.
- `Scanner` mengikuti pengaturan bahasa dan wilayah (locale) komputer. Pada komputer ber-locale Indonesia, pemisah desimal bisa berupa koma (`85,5`), bukan titik (`85.5`), dan hasil `printf` juga bisa tampil dengan koma (`81,00`).
- Pengembangan yang mungkin dilakukan: banyak mahasiswa dengan `ArrayList`, penyimpanan ke file, perhitungan IPK, dan bobot yang bisa diatur pengguna.
