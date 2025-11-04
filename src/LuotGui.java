import javax.swing.plaf.SplitPaneUI;
import java.time.Duration;
import java.time.LocalDate;
import java.time.LocalDateTime;

public class LuotGui {
    private String maLuotGui;
    private LocalDateTime thoiGianVao;
    private LocalDateTime thoiGianRa;
    private String bienSoXe;
    private String trangThai;
    private double phiGui;
    private String maTheXe;
    private String maNhanVien;
    private String maBaiGui;

    // Constructors
    public LuotGui() {}

    public LuotGui(String maLuotGui, LocalDateTime thoiGianVao, String bienSoXe, String maTheXe) {
        this.maLuotGui = maLuotGui;
        this.thoiGianVao = thoiGianVao;
        this.bienSoXe = bienSoXe;
        this.maTheXe = maTheXe;
        this.trangThai = "DANG_GUI";
    }

    // Getters
    public String getMaLuotGui() { return maLuotGui; }
    public LocalDateTime getThoiGianVao() { return thoiGianVao; }
    public LocalDateTime getThoiGianRa() { return thoiGianRa; }
    public String getBienSoXe() { return bienSoXe; }
    public String getTrangThai() { return trangThai; }
    public double getPhiGui() { return phiGui; }
    public String getMaTheXe() { return maTheXe; }
    public String getMaNhanVien() { return maNhanVien; }
    public String getMaBaiGui() { return maBaiGui; }

    // Setters
    public void setThoiGianRa(LocalDateTime thoiGianRa) {
        if (thoiGianRa.isBefore(thoiGianVao)) {
            throw new IllegalArgumentException("Thời gian ra phải sau thời gian vào");
        }
        this.thoiGianRa = thoiGianRa;
    }

    public void setTrangThai(String trangThai) {
        if (!trangThai.equals("DANG_GUI") && !trangThai.equals("DA_TRA")) {
            throw new IllegalArgumentException("Trạng thái không hợp lệ");
        }
        this.trangThai = trangThai;
    }

    // Business method
    public void tinhPhiGui(double giaTheoGio) {
        if (thoiGianRa == null) {
            throw new IllegalStateException("Chưa xác định thời gian ra");
        }
        long hours = java.time.Duration.between(thoiGianVao, thoiGianRa).toHours();
        this.phiGui = hours * giaTheoGio;
    }
}
