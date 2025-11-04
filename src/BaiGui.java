import javax.swing.plaf.SplitPaneUI;
import java.time.Duration;
import java.time.LocalDate;
import java.time.LocalDateTime;
public class BaiGui {
    private String maBaiGui;
    private String tenBaiGui;
    private int sucChua;
    private int choTrong;

    // Constructors
    public BaiGui() {}

    public BaiGui(String maBaiGui, String tenBaiGui, int sucChua) {
        this.maBaiGui = maBaiGui;
        this.tenBaiGui = tenBaiGui;
        this.sucChua = sucChua;
        this.choTrong = sucChua;
    }

    // Getters
    public String getMaBaiGui() { return maBaiGui; }
    public String getTenBaiGui() { return tenBaiGui; }
    public int getSucChua() { return sucChua; }
    public int getChoTrong() { return choTrong; }

    // Setters
    public void setSucChua(int sucChua) {
        if (sucChua <= 0) throw new IllegalArgumentException("Sức chứa phải > 0");
        this.sucChua = sucChua;
    }

    // Business method
    public void capNhatChoTrong(int soLuong) {
        if (choTrong + soLuong < 0 || choTrong + soLuong > sucChua) {
            throw new IllegalStateException("Số chỗ trống không hợp lệ");
        }
        this.choTrong += soLuong;
    }
}
