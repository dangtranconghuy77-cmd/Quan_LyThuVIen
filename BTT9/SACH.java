public abstract class SACH implements IThanhtien {
    protected String maSach;
    protected String tenSach;
    protected int soLuong;
    protected double donGia;
    protected String nhaXuatBan;
    protected String tacGia;
    protected int ngayNhap;
    protected int thangNhap;
    protected int namNhap;

    public SACH(String maSach, String tenSach, int soLuong, double donGia, String nhaXuatBan, String tacGia, int ngayNhap, int thangNhap, int namNhap) {
        this.maSach = maSach;
        this.tenSach = tenSach;
        this.soLuong = soLuong;
        this.donGia = donGia;
        this.nhaXuatBan = nhaXuatBan;
        this.tacGia = tacGia;
        this.ngayNhap = ngayNhap;
        this.thangNhap = thangNhap;
        this.namNhap = namNhap;
    }
    
    public abstract double tinhThanhtien();

    public void hienThiThongTin() {
        System.out.println("Mã sách: " + maSach);
        System.out.println("Tên sách: " + tenSach);
        System.out.println("Số lượng: " + soLuong);
        System.out.println("Đơn giá: " + donGia);
        System.out.println("Nhà xuất bản: " + nhaXuatBan);
        System.out.println("Tác giả: " + tacGia);
        System.out.println("Ngày nhập: " + ngayNhap + "/" + thangNhap + "/" + namNhap);
    }
}