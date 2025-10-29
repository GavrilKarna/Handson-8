package Task2;

public class Dosen extends Pegawai {
    // Properties tambahan
    private String mataKuliah;
    private int pengalamanMengajar;

    // Constructor
    public Dosen(String nip, String nama, String jurusan,
                 String mataKuliah, int pengalamanMengajar) {
        super(nip, nama, jurusan);
        this.mataKuliah = mataKuliah;
        this.pengalamanMengajar = pengalamanMengajar;
        System.out.println("Dosen constructor called");
        // TODO: Implementasi dengan super
    }

    // Override displayInfo
    @Override
    public void displayInfo() {
        // TODO: Override dengan info dosen
        super.displayInfo();
        System.out.println("Mata Kuliah: " + mataKuliah);
        System.out.println("Pengalaman: " + pengalamanMengajar + " tahun");
    }

    // Override clone dengan covariant return type
    @Override
    public Dosen clone() {
        // TODO: Return new Dosen
        return new Dosen(nip, nama, jurusan, mataKuliah, pengalamanMengajar);
    }

    // Override dengan widening access
    @Override
    public void methodProtected() {
        // TODO: Override dari protected ke public
        System.out.println("Public method overriding protected method in Dosen");
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (!(obj instanceof Dosen)) return false;
        Dosen other = (Dosen) obj;
        return this.nip.equals(other.nip);
    }

    @Override
    public int hashCode() {
        return nip.hashCode();
    }
}
