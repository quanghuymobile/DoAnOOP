import javax.swing.plaf.SplitPaneUI;
import java.time.Duration;
import java.time.LocalDate;
import java.time.LocalDateTime;

public class LuotGuiController {
    private LuotGuiService luotGuiService = new LuotGuiService();
    private BaiGuiService baiGuiService = new BaiGuiService();

    // Xử lý gửi xe
    public boolean guiXe(String maLuotGui, String bienSoXe, String maTheXe, String maBaiGui) {
        try {
            // Kiểm tra còn chỗ trống
            if (!baiGuiService.kiemTraChoTrong(maBaiGui)) {
                throw new IllegalStateException("Bãi đã đầy");
            }

            LuotGui luotGui = new LuotGui(maLuotGui, LocalDateTime.now(), bienSoXe, maTheXe);
            luotGui.setMaBaiGui(maBaiGui);

            boolean result = luotGuiService.themLotGui(luotGui);
            if (result) {
                baiGuiService.capNhatChoTrong(maBaiGui, -1); // Giảm 1 chỗ trống
            }
            return result;
        } catch (Exception e) {
            System.out.println("Lỗi: " + e.getMessage());
            return false;
        }
    }

    // Xử lý trả xe
    public double traXe(String maLuotGui) {
        LuotGui luotGui = luotGuiService.timTheoMa(maLuotGui);
        if (luotGui == null) {
            throw new IllegalArgumentException("Không tìm thấy lượt gửi");
        }

        luotGui.setThoiGianRa(LocalDateTime.now());
        luotGui.tinhPhiGui(10000); // Giả định 10,000đ/giờ

        if (luotGuiService.capNhatLuotGui(luotGui)) {
            baiGuiService.capNhatChoTrong(luotGui.getMaBaiGui(), 1); // Tăng 1 chỗ trống
            return luotGui.getPhiGui();
        }
        return -1; // Lỗi
    }
}
