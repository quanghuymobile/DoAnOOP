public class MaCa {
    private String maCa;
    private String tenCa;
    private String gioBatDau;
    private String gioKetThuc;

    // Constructors
    public MaCa() {}

    public MaCa(String maCa, String tenCa, String gioBatDau, String gioKetThuc) {
        this.maCa = maCa;
        this.tenCa = tenCa;
        this.gioBatDau = gioBatDau;
        this.gioKetThuc = gioKetThuc;
    }

    // Getters
    public String getMaCa() { return maCa; }
    public String getTenCa() { return tenCa; }
    public String getGioBatDau() { return gioBatDau; }
    public String getGioKetThuc() { return gioKetThuc; }

    // Setters with validation
    public void setGioBatDau(String gioBatDau) {
        if (!gioBatDau.matches("^([01]?[0-9]|2[0-3]):[0-5][0-9]$")) {
            throw new IllegalArgumentException("Giờ không hợp lệ (HH:mm)");
        }
        this.gioBatDau = gioBatDau;
    }
}
