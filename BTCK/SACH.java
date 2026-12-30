import java.time.LocalDate;

public abstract class SACH implements ITinhTien {
    public static final int NAM_XUAT_BAN_MIN = 1900;

    private String maSach;
    private String tenSach;
    private int soLuong;
    private double donGia;
    private String nhaXuatBan;
    private String tacGia;
    private LocalDate ngayNhap;
    private int namXuatBan;

    // Constructor khong tham so
    public SACH() {
    }

    // Constructor day du tham so, goi setter de kiem tra du lieu
    public SACH(String maSach, String tenSach, int soLuong, double donGia, String nhaXuatBan,
            String tacGia, LocalDate ngayNhap, int namXuatBan) {
        setMaSach(maSach);
        setTenSach(tenSach);
        setSoLuong(soLuong);
        setDonGia(donGia);
        setNhaXuatBan(nhaXuatBan);
        setTacGia(tacGia);
        setNgayNhap(ngayNhap);
        setNamXuatBan(namXuatBan);
        if (namXuatBan > ngayNhap.getYear()) {
            throw new IllegalArgumentException("Nam xuat ban khong duoc sau nam nhap");
        }
    }

    @Override
    public abstract double tinhThanhtien();

    // Tao mot dong du lieu de ghi file, moi lop con tu ghi de
    public abstract String toFileString();

    // Phan du lieu chung khi ghi file, ngan cach bang dau ;
    protected String duLieuChung() {
        return maSach + ";" + tenSach + ";" + soLuong + ";" + donGia + ";" + nhaXuatBan + ";"
                + tacGia + ";" + ngayNhap + ";" + namXuatBan;
    }

    @Override
    public String toString() {
        return "Ma sach: " + maSach
                + "\nTen sach: " + tenSach
                + "\nSo luong: " + soLuong
                + "\nDon gia: " + dinhDangTien(donGia)
                + "\nNha xuat ban: " + nhaXuatBan
                + "\nTac gia: " + tacGia
                + "\nNgay nhap: " + ngayNhap
                + "\nNam xuat ban: " + namXuatBan;
    }

    // Da hinh: println(this) goi toString() cua dung lop con
    public void hienThiThongTin() {
        System.out.println(this.toString());
    }

    public static String dinhDangTien(double tien) {
        return String.format("%,.0f", tien);
    }

    // Chuoi khong duoc rong, khong chua dau ; (vi ; dung de ngan cach trong file)
    private static String kiemTraChuoi(String giaTri, String tenTruong) {
        if (giaTri == null || giaTri.trim().isEmpty() || giaTri.contains(";")) {
            throw new IllegalArgumentException(tenTruong + " khong duoc rong hoac chua dau ;");
        }
        return giaTri.trim();
    }

    // So tien khong duoc am
    protected static double kiemTraTien(double giaTri, String tenTruong) {
        if (!Double.isFinite(giaTri) || giaTri < 0) {
            throw new IllegalArgumentException(tenTruong + " khong hop le (phai >= 0)");
        }
        return giaTri;
    }

    public String getMaSach() {
        return maSach;
    }

    public void setMaSach(String maSach) {
        this.maSach = kiemTraChuoi(maSach, "Ma sach");
    }

    public String getTenSach() {
        return tenSach;
    }

    public void setTenSach(String tenSach) {
        this.tenSach = kiemTraChuoi(tenSach, "Ten sach");
    }

    public int getSoLuong() {
        return soLuong;
    }

    public void setSoLuong(int soLuong) {
        if (soLuong <= 0) {
            throw new IllegalArgumentException("So luong phai lon hon 0");
        }
        this.soLuong = soLuong;
    }

    public double getDonGia() {
        return donGia;
    }

    public void setDonGia(double donGia) {
        this.donGia = kiemTraTien(donGia, "Don gia");
    }

    public String getNhaXuatBan() {
        return nhaXuatBan;
    }

    public void setNhaXuatBan(String nhaXuatBan) {
        this.nhaXuatBan = kiemTraChuoi(nhaXuatBan, "Nha xuat ban");
    }

    public String getTacGia() {
        return tacGia;
    }

    public void setTacGia(String tacGia) {
        this.tacGia = kiemTraChuoi(tacGia, "Tac gia");
    }

    public LocalDate getNgayNhap() {
        return ngayNhap;
    }

    public void setNgayNhap(LocalDate ngayNhap) {
        if (ngayNhap == null || ngayNhap.isAfter(LocalDate.now())) {
            throw new IllegalArgumentException("Ngay nhap khong hop le");
        }
        this.ngayNhap = ngayNhap;
    }

    public int getNamXuatBan() {
        return namXuatBan;
    }

    public void setNamXuatBan(int namXuatBan) {
        if (namXuatBan < NAM_XUAT_BAN_MIN || namXuatBan > LocalDate.now().getYear()) {
            throw new IllegalArgumentException("Nam xuat ban khong hop le: " + namXuatBan);
        }
        this.namXuatBan = namXuatBan;
    }
}