public class SachThamKhao extends SACH {
    public double Thue;
    
    public SachThamKhao(String maSach, String tenSach, int soLuong, double donGia, String nhaXuatBan, String tacGia, int ngayNhap, int thangNhap, int namNhap, double Thue){
        super(maSach, tenSach, soLuong, donGia, nhaXuatBan, tacGia, ngayNhap, thangNhap, namNhap);
        this.Thue = Thue;
    }

    @Override
    public double tinhThanhtien(){
        return soLuong * donGia + Thue;
    }

    @Override
    public void hienThiThongTin(){
        super.hienThiThongTin();
        System.out.println("Thuế: " + Thue);
        System.out.println("Thành tiền: " + tinhThanhtien());
    }
}