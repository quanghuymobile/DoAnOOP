public class BaiGuiController {
    private BaiGuiService baiGuiService = new BaiGuiService();

    // Lấy thông tin bãi xe
    public String getThongTinBaiGui(String maBaiGui) {
        BaiGui baiGui = baiGuiService.timTheoMa(maBaiGui);
        if (baiGui != null) {
            return String.format("Bãi %s: %d/%d chỗ",
                    baiGui.getTenBaiGui(),
                    baiGui.getChoTrong(),
                    baiGui.getSucChua());
        }
        return "Không tìm thấy bãi xe";
    }

    // Thêm bãi xe mới
    public boolean themBaiGui(String maBaiGui, String tenBaiGui, int sucChua) {
        try {
            BaiGui baiGui = new BaiGui(maBaiGui, tenBaiGui, sucChua);
            return baiGuiService.themBaiGui(baiGui);
        } catch (IllegalArgumentException e) {
            System.out.println("Lỗi: " + e.getMessage());
            return false;
        }
    }
}
