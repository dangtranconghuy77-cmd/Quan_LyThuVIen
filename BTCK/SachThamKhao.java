import java.time.LocalDate;

public class SachThamKhao extends SACH {
    private double thue;

    public SachThamKhao() {
    }

    public SachThamKhao(String maSach, String tenSach, int soLuong, double donGia, String nhaXuatBan,
            String tacGia, LocalDate ngayNhap, int namXuatBan, double thue) {
        super(maSach, tenSach, soLuong, donGia, nhaXuatBan, tacGia, ngayNhap, namXuatBan);
        setThue(thue);
    }

    public double getThue() {
        return thue;
    }

    public void setThue(double thue) {
        this.thue = kiemTraTien(thue, "Thue");
    }

    @Override
    public double tinhThanhtien() {
        return getSoLuong() * getDonGia() + thue;
    }

    @Override
    public String toString() {
        return "Loai: Sach tham khao\n" + super.toString()
                + "\nThue: " + dinhDangTien(thue)
                + "\nThanh tien: " + dinhDangTien(tinhThanhtien());
    }

    @Override
    public String toFileString() {
        return "TK;" + duLieuChung() + ";" + thue;
    }
}