import java.time.LocalDate;

public class SachGiaoKhoa extends SACH {
    private String tinhTrang = "moi";

    public SachGiaoKhoa() {
    }

    public SachGiaoKhoa(String maSach, String tenSach, int soLuong, double donGia, String nhaXuatBan,
            String tacGia, LocalDate ngayNhap, int namXuatBan, String tinhTrang) {
        super(maSach, tenSach, soLuong, donGia, nhaXuatBan, tacGia, ngayNhap, namXuatBan);
        setTinhTrang(tinhTrang);
    }

    public String getTinhTrang() {
        return tinhTrang;
    }

    public void setTinhTrang(String tinhTrang) {
        if (!"moi".equalsIgnoreCase(tinhTrang) && !"cu".equalsIgnoreCase(tinhTrang)) {
            throw new IllegalArgumentException("Tinh trang phai la moi hoac cu");
        }
        this.tinhTrang = tinhTrang.toLowerCase();
    }

    @Override
    public double tinhThanhtien() {
        double thanhTien = getSoLuong() * getDonGia();
        if (tinhTrang.equals("cu")) {
            return thanhTien * 0.5;
        }
        return thanhTien;
    }

    @Override
    public String toString() {
        return "Loai: Sach giao khoa\n" + super.toString()
                + "\nTinh trang: " + tinhTrang
                + "\nThanh tien: " + dinhDangTien(tinhThanhtien());
    }

    @Override
    public String toFileString() {
        return "GK;" + duLieuChung() + ";" + tinhTrang;
    }
}