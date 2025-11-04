import javax.swing.plaf.SplitPaneUI;
import java.time.Duration;
import java.time.LocalDate;
import java.time.LocalDateTime;

public class TheXe {
    private String maTheXe;
    private String maThe;
    private LocalDate ngayHetHan;
    private String loaiThe;
    private String maKhachHang;

    // Constructors
    public TheXe() {}

    public TheXe(String maTheXe, String maThe, LocalDate ngayHetHan, String loaiThe, String maKhachHang) {
        this.maTheXe = maTheXe;
        this.maThe = maThe;
        this.ngayHetHan = ngayHetHan;
        this.loaiThe = loaiThe;
        this.maKhachHang = maKhachHang;
    }

    // Getters
    public String getMaTheXe() { return maTheXe; }
    public String getMaThe() { return maThe; }
    public LocalDate getNgayHetHan() { return ngayHetHan; }
    public String getLoaiThe() { return loaiThe; }
    public String getMaKhachHang() { return maKhachHang; }

    // Setters with validation
    public void setMaTheXe(String maTheXe) {
        if (maTheXe == null || maTheXe.trim().isEmpty()) {
            throw new IllegalArgumentException("Mã thẻ xe không được trống");
        }
        this.maTheXe = maTheXe;
    }

    public void setLoaiThe(String loaiThe) {
        if (!loaiThe.equalsIgnoreCase("VIP") && !loaiThe.equalsIgnoreCase("THUONG")) {
            throw new IllegalArgumentException("Loại thẻ chỉ có thể là VIP hoặc THƯỜNG");
        }
        this.loaiThe = loaiThe.toUpperCase();
    }

    // Business method
    public boolean isExpired() {
        return LocalDate.now().isAfter(ngayHetHan);
    }
}
