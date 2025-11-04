public class KhachHangController {
    private KhachHangService khachHangService = new KhachHangService();

    // Đăng ký khách hàng mới
    public boolean dangKyKhachHang(String maKhachHang, String hoTen, String sdt) {
        try {
            KhachHang kh = new KhachHang(maKhachHang, hoTen, sdt);
            return khachHangService.themKhachHang(kh);
        } catch (IllegalArgumentException e) {
            System.out.println("Lỗi: " + e.getMessage());
            return false;
        }
    }

    // Tìm khách hàng theo số điện thoại
    public KhachHang timKhachHang(String sdt) {
        return khachHangService.timTheoSDT(sdt);
    }
}