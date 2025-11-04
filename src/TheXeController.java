import javax.swing.plaf.SplitPaneUI;
import java.time.Duration;
import java.time.LocalDate;
import java.time.LocalDateTime;

public class TheXeController {
    private TheXeService theXeService = new TheXeService();

    // Thêm thẻ xe mới
    public boolean themTheXe(String maTheXe, String maThe, LocalDate ngayHetHan, String loaiThe, String maKhachHang) {
        try {
            TheXe theXe = new TheXe(maTheXe, maThe, ngayHetHan, loaiThe, maKhachHang);
            return theXeService.themTheXe(theXe);
        } catch (IllegalArgumentException e) {
            System.out.println("Lỗi: " + e.getMessage());
            return false;
        }
    }

    // Gia hạn thẻ xe
    public boolean giaHanThe(String maTheXe, int soThang) {
        return theXeService.giaHanThe(maTheXe, soThang);
    }

    // Lấy danh sách thẻ sắp hết hạn
    public List<TheXe> getTheSapHetHan() {
        return theXeService.getTheSapHetHan(7); // 7 ngày trước hết hạn
    }
}
