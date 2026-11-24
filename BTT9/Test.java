import java.util.ArrayList;
import java.util.Scanner;

public class Test {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<SACH> danhsachSach = new ArrayList<>();

        System.out.print("Nhap so luong Sach: ");
        int n = sc.nextInt();
        sc.nextLine();

        for (int i = 1; i <= n; i++) {
            System.out.println("Nhap sach thu " + i);
            System.out.println("1.Sach giao khoa");
            System.out.println("2.Sach tham khao");
            System.out.print("Chon loai sach: ");
            int loai = sc.nextInt();
            sc.nextLine();

            if (loai != 1 && loai != 2) {
                System.out.println("Loai sach khong hop le");
                i--;
                continue;
            }

            //Nhap thong tin chung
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
                System.out.print("Nhap tinh trang (moi/cu): "); // data của sgk
                String tinhTrang = sc.nextLine();

                SachGiaoKhoa sgk = new SachGiaoKhoa(maSach, tenSach, soLuong, donGia, nhaXuatBan, tacGia, ngayNhap, thangNhap, namNhap, tinhTrang);
                danhsachSach.add(sgk);

            } else {
                //sach tham khao
                System.out.print("Nhap thue: ");
                double Thue = sc.nextDouble();
                sc.nextLine();

                SachThamKhao stk = new SachThamKhao(maSach, tenSach, soLuong, donGia, nhaXuatBan, tacGia, ngayNhap, thangNhap, namNhap, Thue);
                danhsachSach.add(stk);
            }
        }

        //Xuat danh sach
        System.out.println("Danh sach SACH");
        for (SACH sach : danhsachSach) {
            sach.hienThiThongTin();
        }

        //tinh tong thanh tien tung loai sach
        double tongtiensgk = 0;
        double tongtienstk = 0;

        //tinh trung binh don gia sach tham khao
        double tongDonGiaThamKhao = 0;
        int demSachThamKhao = 0;
        int demSachGiaoKhoa = 0;

        for (SACH sach : danhsachSach) {
            if (sach instanceof SachGiaoKhoa) {
                tongtiensgk += sach.thanhTien();
                demSachGiaoKhoa++;
            }

            if (sach instanceof SachThamKhao) {
                tongtienstk += sach.thanhTien();
                tongDonGiaThamKhao += sach.donGia;
                demSachThamKhao++;
            }
        }

        System.out.println("KET QUA");
        if (demSachGiaoKhoa > 0){
            System.out.println("Tong thanh tien sach giao khoa: " + tongtiensgk);
            System.out.println("Tong thanh tien sach tham khao: " + tongtienstk);
        }

        if (demSachThamKhao > 0) {
        System.out.println("Tong thanh tien sach tham khao: " + tongtienstk);

        double trungbinhdongia = tongDonGiaThamKhao / demSachThamKhao;

        System.out.println("Trung binh don gia sach tham khao: " + trungbinhdongia);
        }

        //tìm sách giáo khoa theo nhà xuất bản x
        System.out.print("Nhap ten nha xuat ban: ");
        String X = sc.nextLine();

        boolean timThay = false;

        System.out.println("Sach giao khoa cua nha xuat ban " + X);

        for (SACH sach : danhsachSach) {
            if (sach instanceof SachGiaoKhoa && sach.nhaXuatBan.equalsIgnoreCase(X)) {
                sach.hienThiThongTin();
                timThay = true;
            }
        }

        if (!timThay) {
            System.out.println("Khong tim thay sach giao khoa cua nha xuat ban " + X);
        }
    }
}
