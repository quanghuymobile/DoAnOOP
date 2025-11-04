import javax.swing.plaf.SplitPaneUI;
import java.time.Duration;
import java.time.LocalDate;
import java.time.LocalDateTime;

public class NhanVien {
    private String maNhanVien;
    private String hoTen;
    private LocalDate ngaySinh;
    private String gioiTinh;
    private String diaChi;
    private String sdt;
    private String maCa;
    private int tuoi;

    // Constructors
    public NhanVien() {}

    public NhanVien(String maNhanVien, String hoTen, LocalDate ngaySinh) {
        this.maNhanVien = maNhanVien;
        this.hoTen = hoTen;
        this.ngaySinh = ngaySinh;
        tinhTuoi(); // Auto-calculate age
    }

    // Getters
    public String getMaNhanVien() { return maNhanVien; }
    public String getHoTen() { return hoTen; }
    public LocalDate getNgaySinh() { return ngaySinh; }
    public String getGioiTinh() { return gioiTinh; }
    public String getDiaChi() { return diaChi; }
    public String getSdt() { return sdt; }
    public String getMaCa() { return maCa; }
    public int getTuoi() { return tuoi; }

    // Setters
    public void setSdt(String sdt) {
        if (!sdt.matches("^(0|\\+84)\\d{9}$")) {
            throw new IllegalArgumentException("Số điện thoại không hợp lệ");
        }
        this.sdt = sdt;
    }

    public void setNgaySinh(LocalDate ngaySinh) {
        this.ngaySinh = ngaySinh;
        tinhTuoi();
    }

    // Business method
    private void tinhTuoi() {
        this.tuoi = Period.between(ngaySinh, LocalDate.now()).getYears();
    }
}