package tugaspbo13;

public class Mhs {
    // Encapsulation: menggunakan modifier private untuk keamanan data
    private String nim;
    private String nama;
    private double nilaiUts;
    private double nilaiUas;
    private double nilaiTugas;

    // Constructor untuk inisialisasi data
    public Mhs(String nim, String nama, double nilaiUts, double nilaiUas, double nilaiTugas) {
        this.nim = nim;
        this.nama = nama;
        this.nilaiUts = nilaiUts;
        this.nilaiUas = nilaiUas;
        this.nilaiTugas = nilaiTugas;
    }

    // Method untuk menghitung nilai akhir (35% UTS + 35% UAS + 30% Tugas)
    public double hitungNilaiAkhir() {
        return (nilaiUts * 0.35) + (nilaiUas * 0.35) + (nilaiTugas * 0.30);
    }

    // Method untuk menentukan Nilai Huruf
    public String getNilaiHuruf(double nilaiAkhir) {
        if (nilaiAkhir >= 85) return "A";
        else if (nilaiAkhir >= 70) return "B";
        else if (nilaiAkhir >= 55) return "C";
        else if (nilaiAkhir >= 40) return "D";
        else return "E";
    }

    // Method untuk menentukan Predikat berdasarkan Nilai Huruf
    public String getPredikat(String nilaiHuruf) {
        switch (nilaiHuruf) {
            case "A": return "Sangat Baik";
            case "B": return "Baik";
            case "C": return "Cukup";
            case "D": return "Kurang";
            default: return "Gagal";
        }
    }
}