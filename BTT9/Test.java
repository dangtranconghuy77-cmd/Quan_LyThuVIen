
import java.util.ArrayList;
import java.util.Scanner;

public class Test {

    // Phuong thuc nhap sach
    public static SACH nhapSach(Scanner sc, int loai) {
        System.out.print("Nhap ma sach: ");
        String maSach = sc.nextLine();

        System.out.print("Nhap ten sach: ");
        String tenSach = sc.nextLine();

        System.out.print("Nhap so luong: ");
        int soLuong = sc.nextInt();

        System.out.print("Nhap don gia: ");
        double donGia = sc.nextDouble();
        sc.nextLine();

        System.out.print("Nhap nha xuat ban: ");
        String nhaXuatBan = sc.nextLine();

        System.out.print("Nhap tac gia: ");
        String tacGia = sc.nextLine();

        System.out.print("Nhap ngay nhap: ");
        int ngayNhap = sc.nextInt();

        System.out.print("Nhap thang nhap: ");
        int thangNhap = sc.nextInt();

        System.out.print("Nhap nam nhap: ");
        int namNhap = sc.nextInt();
        sc.nextLine();

        if (loai == 1) {
            System.out.print("Nhap tinh trang (moi/cu): ");
            String tinhTrang = sc.nextLine();

            return new SachGiaoKhoa(maSach, tenSach, soLuong,
                    donGia, nhaXuatBan, tacGia, ngayNhap,
                    thangNhap, namNhap, tinhTrang);

        } else {
            System.out.print("Nhap thue: ");
            double Thue = sc.nextDouble();
            sc.nextLine();

            return new SachThamKhao(maSach, tenSach, soLuong,
                    donGia, nhaXuatBan, tacGia, ngayNhap,
                    thangNhap, namNhap, Thue);
        }
    }

    // Phuong thuc them sach
    public static void themSach(ArrayList<SACH> ds, Scanner sc) {
        System.out.println("1. Sach giao khoa");
        System.out.println("2. Sach tham khao");
        System.out.print("Chon loai sach: ");
        int loai = sc.nextInt();
        sc.nextLine();

        if (loai != 1 && loai != 2) {
            System.out.println("Loai sach khong hop le!");
            return;
        }

        SACH sach = nhapSach(sc, loai);
        ds.add(sach);

        System.out.println("Them sach thanh cong!");
    }

    // Phuong thuc sua sach
    public static void suaSach(ArrayList<SACH> ds, Scanner sc) {
        System.out.print("Nhap ma sach can sua: ");
        String ma = sc.nextLine();

        for (int i = 0; i < ds.size(); i++) {
            SACH sach = ds.get(i);

            if (sach.maSach.equalsIgnoreCase(ma)) {
                System.out.println("Nhap thong tin moi:");

                int loai;

                if (sach instanceof SachGiaoKhoa) {
                    loai = 1;
                } else {
                    loai = 2;
                }

                SACH sachMoi = nhapSach(sc, loai);
                ds.set(i, sachMoi);

                System.out.println("Sua sach thanh cong!");
                return;
            }
        }

        System.out.println("Khong tim thay sach!");
    }

    // Phuong thuc xoa sach
    public static void xoaSach(ArrayList<SACH> ds, Scanner sc) {
        System.out.print("Nhap ma sach can xoa: ");
        String ma = sc.nextLine();

        for (int i = 0; i < ds.size(); i++) {
            if (ds.get(i).maSach.equalsIgnoreCase(ma)) {
                ds.remove(i);
                System.out.println("Xoa sach thanh cong!");
                return;
            }
        }

        System.out.println("Khong tim thay sach!");
    }

    // Phuong thuc hien thi danh sach sach
    public static void hienThiDanhSach(ArrayList<SACH> ds) {
        if (ds.isEmpty()) {
            System.out.println("Thu vien chua co sach!");
            return;
        }

        System.out.println("\nDANH SACH SACH");

        for (SACH sach : ds) {
            sach.hienThiThongTin();
            System.out.println("----------------------");
        }
    }

    // Phuong thuc tinh tong tien tat ca sach
    public static void tinhTongTien(ArrayList<SACH> ds) {
        double tongTien = 0;

        for (SACH sach : ds) {
            tongTien += sach.tinhThanhtien();
        }

        System.out.println("Tong tien tat ca sach: " + tongTien);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<SACH> danhsachSach = new ArrayList<>();

        int chon;

        do {
            System.out.println("\n========== QUAN LY THU VIEN ==========");
            System.out.println("1. Them sach");
            System.out.println("2. Sua sach");
            System.out.println("3. Xoa sach");
            System.out.println("4. Hien thi danh sach sach");
            System.out.println("5. Tinh tong tien tat ca sach");
            System.out.println("0. Thoat");
            System.out.println("=====================================");
            System.out.print("Nhap lua chon: ");

            chon = sc.nextInt();
            sc.nextLine();

            switch (chon) {
                case 1:
                    themSach(danhsachSach, sc);
                    break;

                case 2:
                    suaSach(danhsachSach, sc);
                    break;

                case 3:
                    xoaSach(danhsachSach, sc);
                    break;

                case 4:
                    hienThiDanhSach(danhsachSach);
                    break;

                case 5:
                    tinhTongTien(danhsachSach);
                    break;

                case 0:
                    System.out.println("Thoat chuong trinh!");
                    break;

                default:
                    System.out.println("Lua chon khong hop le!");
            }

        } while (chon != 0);
    }
}
