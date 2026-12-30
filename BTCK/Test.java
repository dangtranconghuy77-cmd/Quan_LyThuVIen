import java.io.IOException;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.Scanner;

public class Test {
    private static final String TEN_FILE = "SACH.TXT";
    private static final Scanner sc = new Scanner(System.in);

    private static String nhapChuoi(String loiNhac) {
        System.out.print(loiNhac);
        return sc.nextLine().trim();
    }

    // Nhap lai cho den khi dung so nguyen
    private static int nhapSoNguyen(String loiNhac) {
        while (true) {
            try {
                return Integer.parseInt(nhapChuoi(loiNhac));
            } catch (NumberFormatException e) {
                System.out.println("Phai nhap so nguyen!");
            }
        }
    }

    // Nhap lai cho den khi dung so
    private static double nhapSoThuc(String loiNhac) {
        while (true) {
            try {
                return Double.parseDouble(nhapChuoi(loiNhac));
            } catch (NumberFormatException e) {
                System.out.println("Phai nhap so!");
            }
        }
    }

    // Nhap lai cho den khi dung ngay
    private static LocalDate nhapNgay(String loiNhac) {
        while (true) {
            try {
                LocalDate ngay = LocalDate.parse(nhapChuoi(loiNhac));
                if (ngay.getYear() >= SACH.NAM_XUAT_BAN_MIN && !ngay.isAfter(LocalDate.now())) {
                    return ngay;
                }
                System.out.println("Ngay nhap phai tu nam " + SACH.NAM_XUAT_BAN_MIN + " den hom nay!");
            } catch (DateTimeParseException e) {
                System.out.println("Ngay khong hop le! Nhap nam-thang-ngay, vi du 2026-09-05");
            }
        }
    }

    // loai 1: sach giao khoa, loai 2: sach tham khao
    private static SACH nhapSach(int loai) {
        String maSach = nhapChuoi("Nhap ma sach: ");
        String tenSach = nhapChuoi("Nhap ten sach: ");
        int soLuong = nhapSoNguyen("Nhap so luong: ");
        while (soLuong <= 0) {
            System.out.println("So luong phai lon hon 0!");
            soLuong = nhapSoNguyen("Nhap so luong: ");
        }
        double donGia = nhapSoThuc("Nhap don gia: ");
        String nhaXuatBan = nhapChuoi("Nhap nha xuat ban: ");
        String tacGia = nhapChuoi("Nhap tac gia: ");
        LocalDate ngayNhap = nhapNgay("Nhap ngay nhap (yyyy-MM-dd): ");
        int namXuatBan = nhapSoNguyen("Nhap nam xuat ban: ");
        while (namXuatBan < SACH.NAM_XUAT_BAN_MIN || namXuatBan > ngayNhap.getYear()) {
            System.out.println("Nam xuat ban phai tu " + SACH.NAM_XUAT_BAN_MIN + " den " + ngayNhap.getYear() + "!");
            namXuatBan = nhapSoNguyen("Nhap nam xuat ban: ");
        }

        if (loai == 1) {
            String tinhTrang = nhapChuoi("Nhap tinh trang (moi/cu): ");
            return new SachGiaoKhoa(maSach, tenSach, soLuong, donGia, nhaXuatBan, tacGia,
                    ngayNhap, namXuatBan, tinhTrang);
        }
        double thue = nhapSoThuc("Nhap thue: ");
        return new SachThamKhao(maSach, tenSach, soLuong, donGia, nhaXuatBan, tacGia,
                ngayNhap, namXuatBan, thue);
    }

    private static void themSach(DSSach ds) {
        int loai = nhapSoNguyen("Chon loai sach (1. Giao khoa, 2. Tham khao): ");
        if (loai != 1 && loai != 2) {
            throw new IllegalArgumentException("Loai sach khong hop le");
        }
        ds.them(nhapSach(loai));
        System.out.println("Them sach thanh cong!");
    }

    private static void suaSach(DSSach ds) throws KhongTimThaySachException {
        String ma = nhapChuoi("Nhap ma sach can sua: ");
        int loai = ds.timKiem(ma) instanceof SachGiaoKhoa ? 1 : 2;
        System.out.println("Nhap thong tin moi:");
        ds.sua(ma, nhapSach(loai));
        System.out.println("Sua sach thanh cong!");
    }

    private static void inMenu() {
        System.out.println("\n========== QUAN LY THU VIEN ==========");
        System.out.println("1. Them sach");
        System.out.println("2. Sua sach");
        System.out.println("3. Xoa sach");
        System.out.println("4. Tim sach theo ma");
        System.out.println("5. Hien thi danh sach sach");
        System.out.println("6. Hien thi tung loai sach");
        System.out.println("7. Thong ke");
        System.out.println("8. Xuat sach giao khoa theo nha xuat ban");
        System.out.println("9. Ghi file " + TEN_FILE);
        System.out.println("10. Doc file " + TEN_FILE);
        System.out.println("11. Sap xep theo thanh tien");
        System.out.println("0. Thoat");
        System.out.println("=====================================");
    }

    public static void main(String[] args) {
        DSSach ds = new DSSach();
        SACH sachGK = new SachGiaoKhoa("GK01", "Toan 10", 10, 20000, "Giao Duc",
                "Nguyen Van A", LocalDate.of(2026, 9, 5), 2025, "moi");
        SACH sachTK = new SachThamKhao("TK01", "Lap trinh Java", 5, 90000, "Tre",
                "Tran Van B", LocalDate.of(2026, 10, 10), 2024, 5000);
        ds.them(sachGK);
        ds.them(sachTK);
        ds.hienThi();

        int chon;
        do {
            inMenu();
            chon = nhapSoNguyen("Nhap lua chon: ");

            try {
                switch (chon) {
                    case 1:
                        themSach(ds);
                        break;
                    case 2:
                        suaSach(ds);
                        break;
                    case 3:
                        ds.xoa(nhapChuoi("Nhap ma sach can xoa: "));
                        System.out.println("Xoa sach thanh cong!");
                        break;
                    case 4:
                        ds.timKiem(nhapChuoi("Nhap ma sach can tim: ")).hienThiThongTin();
                        break;
                    case 5:
                        ds.hienThi();
                        break;
                    case 6:
                        ds.hienThiTungLoai();
                        break;
                    case 7:
                        ds.thongKe();
                        break;
                    case 8:
                        ds.xuatSachGiaoKhoaTheoNXB(nhapChuoi("Nhap nha xuat ban: "));
                        break;
                    case 9:
                        ds.ghiFile(TEN_FILE);
                        break;
                    case 10:
                        ds.docFile(TEN_FILE);
                        break;
                    case 11:
                        ds.sapXepTheoThanhTien();
                        break;
                    case 0:
                        System.out.println("Thoat chuong trinh!");
                        break;
                    default:
                        System.out.println("Lua chon khong hop le!");
                }
            } catch (KhongTimThaySachException | IllegalArgumentException e) {
                System.out.println("Loi: " + e.getMessage());
            } catch (IOException e) {
                System.out.println("Loi doc/ghi file: " + e.getMessage());
            }
        } while (chon != 0);
    }
}