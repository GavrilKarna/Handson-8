package Task1;

public class BasicInheritancePractice {
    public static void main(String[] args) {
        /*
         * PRAKTIK HANDS-ON: Basic Inheritance
         *
         * Instruksi: Lengkapi semua latihan di bawah ini untuk menguasai
         * konsep dasar inheritance, penggunaan super, dan hierarki class.
         */

        System.out.println("=== INHERITANCE DASAR ===");

        // Latihan 1: Membuat hierarki kendaraan sederhana
        // - Buat object dari class Mobil dengan parameter:
        //   merk: "Toyota", warna: "Hitam", tahun: 2022, jumlahPintu: 4, jenisBahanBakar: "Bensin"
        // - Panggil method displayInfo()
        // - Panggil method nyalakanAC()

        Mobil mobil = new Mobil("Toyota", "Hitam", 2022, 4, "Bensin");
        mobil.displayInfo();
        mobil.nyalakanAC();

        // Latihan 2: Membuat hierarki kendaraan Motor
        // - Buat object dari class Motor dengan parameter:
        //   merk: "Honda", warna: "Merah", tahun: 2023, jenisMotor: "Sport"
        // - Panggil method displayInfo()
        // - Panggil method klakson()
        // - Panggil method lakukanWheely()

        Motor motor = new Motor("Honda", "Merah", 2023, "Sport");
        motor.displayInfo();
        motor.klakson();
        motor.lakukanWheely();

        System.out.println("\n=== PENGGUNAAN SUPER ===");

        // Latihan 3: Memanggil constructor parent
        // - Buat object Truk dengan parameter:
        //   merk: "Mitsubishi", warna: "Putih", tahun: 2021, kapasitasMuatan: 5.0, jumlahRoda: 6
        // - Panggil method displayInfo()

        Truk truk = new Truk("Mitsubishi", "Putih", 2021, 5.0, 6);
        truk.displayInfo();

        // Latihan 4: Mengakses method parent dengan super
        // - Panggil method klakson() dari object Truk
        // - Method klakson() di Truk harus memanggil super.klakson() terlebih dahulu
        // - Kemudian tambahkan suara klakson truk yang lebih keras

        truk.klakson();

        System.out.println("\n=== MULTILEVEL INHERITANCE ===");

        // Latihan 5: Membuat hierarki 3 level
        // - Buat object MobilSport dengan parameter:
        //   merk: "Ferrari", warna: "Merah", tahun: 2024, jumlahPintu: 2,
        //   jenisBahanBakar: "Bensin", turbo: true, kecepatanMaksimal: 320
        // - Panggil method displayInfo()
        // - Panggil method aktifkanTurbo()

        MobilSport mobilSport = new MobilSport("Ferrari", "Merah", 2024, 2, "Bensin", true, 320);
        mobilSport.displayInfo();
        mobilSport.aktifkanTurbo();

        System.out.println("\n=== TESTING INHERITANCE ===");

        // Latihan 6: Menggunakan instanceof
        // - Cek apakah mobilSport instanceof MobilSport
        // - Cek apakah mobilSport instanceof Mobil
        // - Cek apakah mobilSport instanceof Kendaraan
        // - Cek apakah mobilSport instanceof Object

        System.out.println("mobilSport instanceof MobilSport: " + (mobilSport instanceof MobilSport));
        System.out.println("mobilSport instanceof Mobil: " + (mobilSport instanceof Mobil));
        System.out.println("mobilSport instanceof Kendaraan: " + (mobilSport instanceof Kendaraan));
        System.out.println("mobilSport instanceof Object: " + (mobilSport instanceof Object));

        // Latihan 7: Akses level dan inheritance
        // - Coba akses property protected (merk, warna, tahunProduksi) dari child class -> BISA
        // - Coba akses property private (nomorRangka) langsung dari child class -> TIDAK BISA
        // - Gunakan getter untuk akses private property

        System.out.println("Protected property (merk): " + mobilSport.merk);
        mobilSport.setNomorRangka("FRR2024001");
        System.out.println("Private property via getter (nomorRangka): " + mobilSport.getNomorRangka());
    }
}
