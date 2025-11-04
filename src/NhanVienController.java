public class NhanVienController {
    private NhanVienService nhanVienService = new NhanVienService();

    // Đăng nhập nhân viên
    public NhanVien dangNhap(String maNhanVien, String maCa) {
        NhanVien nv = nhanVienService.timTheoMa(maNhanVien);
        if (nv != null && nv.getMaCa().equals(maCa)) {
            return nv;
        }
        return null;
    }

    // Phân ca làm việc
    public boolean phanCa(String maNhanVien, String maCa) {
        return nhanVienService.capNhatCa(maNhanVien, maCa);
    }
}
