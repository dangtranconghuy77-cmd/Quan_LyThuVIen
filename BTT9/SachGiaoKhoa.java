public class SachGiaoKhoa extends SACH {
    private String tinhTrang;

    public SachGiaoKhoa(String maSach, String tenSach, int soLuong, double donGia, String nhaXuatBan, String tacGia, int ngayNhap, int thangNhap, int namNhap, String tinhTrang) {
        super(maSach, tenSach, soLuong, donGia, nhaXuatBan, tacGia, ngayNhap, thangNhap, namNhap);
        this.tinhTrang = tinhTrang;
    }

    @Override 
    public double tinhThanhtien(){
        if (tinhTrang.equalsIgnoreCase("moi")) {
            return soLuong * donGia;
        } else if (tinhTrang.equalsIgnoreCase("cu")) {
            return soLuong * donGia * 0.5;
        } else {
            return 0; // Trường hợp không hợp lệ
        }
    }
    
    @Override
    public void hienThiThongTin() {
        super.hienThiThongTin();
        System.out.println("Tình trạng: " + tinhTrang);
        System.out.println("Thành tiền: " + tinhThanhtien());
    }
}
