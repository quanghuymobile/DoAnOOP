public class KhachHang {
    private String maKhachHang;
    private String hoTen;
    private String sdt;

    // Constructors
    public KhachHang() {}

    public KhachHang(String maKhachHang, String hoTen, String sdt) {
        this.maKhachHang = maKhachHang;
        this.hoTen = hoTen;
        this.sdt = sdt;
    }

    // Getters
    public String getMaKhachHang() { return maKhachHang; }
    public String getHoTen() { return hoTen; }
    public String getSdt() { return sdt; }

    // Setters
    public void setSdt(String sdt) {
        if (!sdt.matches("^(0|\\+84)\\d{9}$")) {
            throw new IllegalArgumentException("Số điện thoại không hợp lệ");
        }
        this.sdt = sdt;
    }

    @Override
    public String toString() {
        return hoTen + " - " + sdt;
    }
}
