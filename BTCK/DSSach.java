import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.time.DateTimeException;
import java.time.LocalDate;
import java.util.ArrayList;

public class DSSach {
    private ArrayList<SACH> ds = new ArrayList<>();

    // Tra ve sach co ma can tim, null neu khong co
    private SACH timTheoMa(String ma) {
        for (SACH sach : ds) {
            if (sach.getMaSach().equalsIgnoreCase(ma)) {
                return sach;
            }
        }
        return null;
    }

    public void them(SACH sach) {
        if (timTheoMa(sach.getMaSach()) != null) {
            throw new IllegalArgumentException("Ma sach da ton tai: " + sach.getMaSach());
        }
        ds.add(sach);
    }

    public SACH timKiem(String ma) throws KhongTimThaySachException {
        SACH sach = timTheoMa(ma);
        if (sach == null) {
            throw new KhongTimThaySachException("Khong tim thay sach co ma: " + ma);
        }
        return sach;
    }

    public void sua(String ma, SACH sachMoi) throws KhongTimThaySachException {
        SACH sachCu = timKiem(ma);
        SACH sachTrungMa = timTheoMa(sachMoi.getMaSach());
        if (sachTrungMa != null && sachTrungMa != sachCu) {
            throw new IllegalArgumentException("Ma sach da ton tai: " + sachMoi.getMaSach());
        }
        ds.set(ds.indexOf(sachCu), sachMoi);
    }

    public void xoa(String ma) throws KhongTimThaySachException {
        ds.remove(timKiem(ma));
    }

    public void hienThi() {
        if (ds.isEmpty()) {
            System.out.println("Thu vien chua co sach!");
            return;
        }
        for (SACH sach : ds) {
            sach.hienThiThongTin();
            System.out.println("----------------------");
        }
    }

    // Sap xep tang dan theo thanh tien roi hien thi
    public void sapXepTheoThanhTien() {
        ds.sort((a, b) -> Double.compare(a.tinhThanhtien(), b.tinhThanhtien()));
        hienThi();
    }

    public void hienThiTungLoai() {
        System.out.println("\n===== SACH GIAO KHOA =====");
        for (SACH sach : ds) {
            if (sach instanceof SachGiaoKhoa) {
                sach.hienThiThongTin();
                System.out.println("----------------------");
            }
        }
        System.out.println("\n===== SACH THAM KHAO =====");
        for (SACH sach : ds) {
            if (sach instanceof SachThamKhao) {
                sach.hienThiThongTin();
                System.out.println("----------------------");
            }
        }
    }

    // Tong tien tung loai, tong tien tat ca, trung binh don gia sach tham khao
    public void thongKe() {
        double tongGiaoKhoa = 0;
        double tongThamKhao = 0;
        double tongDonGiaThamKhao = 0;
        int soSachThamKhao = 0;

        for (SACH sach : ds) {
            if (sach instanceof SachGiaoKhoa) {
                tongGiaoKhoa += sach.tinhThanhtien();
            } else {
                tongThamKhao += sach.tinhThanhtien();
                tongDonGiaThamKhao += sach.getDonGia();
                soSachThamKhao++;
            }
        }

        System.out.println("Tong tien sach giao khoa: " + SACH.dinhDangTien(tongGiaoKhoa));
        System.out.println("Tong tien sach tham khao: " + SACH.dinhDangTien(tongThamKhao));
        System.out.println("Tong tien tat ca sach: " + SACH.dinhDangTien(tongGiaoKhoa + tongThamKhao));

        if (soSachThamKhao == 0) {
            System.out.println("Chua co sach tham khao de tinh trung binh don gia.");
        } else {
            System.out.println("Trung binh don gia sach tham khao: "
                    + SACH.dinhDangTien(tongDonGiaThamKhao / soSachThamKhao));
        }
    }

    public void xuatSachGiaoKhoaTheoNXB(String nhaXuatBan) throws KhongTimThaySachException {
        boolean timThay = false;
        for (SACH sach : ds) {
            if (sach instanceof SachGiaoKhoa && sach.getNhaXuatBan().equalsIgnoreCase(nhaXuatBan)) {
                sach.hienThiThongTin();
                System.out.println("----------------------");
                timThay = true;
            }
        }
        if (!timThay) {
            throw new KhongTimThaySachException("Khong co sach giao khoa cua NXB: " + nhaXuatBan);
        }
    }

    public void ghiFile(String tenFile) throws IOException {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(tenFile))) {
            for (SACH sach : ds) {
                bw.write(sach.toFileString());
                bw.newLine();
            }
        }
        System.out.println("Da ghi " + ds.size() + " sach vao file " + tenFile);
    }

    // Du lieu trong file se thay cho danh sach hien tai
    public void docFile(String tenFile) throws IOException {
        try (BufferedReader br = new BufferedReader(new FileReader(tenFile))) {
            ds.clear();
            String dong;
            int soDong = 0;
            int soDongLoi = 0;

            while ((dong = br.readLine()) != null) {
                soDong++;
                try {
                    them(taoSachTuDong(dong));
                } catch (IllegalArgumentException | DateTimeException e) {
                    soDongLoi++;
                    System.out.println("Bo qua dong " + soDong + ": " + e.getMessage());
                }
            }
            System.out.println("Da doc " + ds.size() + " sach, bo qua " + soDongLoi + " dong loi.");
        }
    }

    // Doi mot dong trong file thanh doi tuong sach, du lieu sai se nem ngoai le
    private SACH taoSachTuDong(String dong) {
        String[] p = dong.split(";");
        if (p.length != 10) {
            throw new IllegalArgumentException("Sai so truong du lieu");
        }

        int soLuong = Integer.parseInt(p[3]);
        double donGia = Double.parseDouble(p[4]);
        LocalDate ngayNhap = LocalDate.parse(p[7]);
        int namXuatBan = Integer.parseInt(p[8]);

        if (p[0].equals("GK")) {
            return new SachGiaoKhoa(p[1], p[2], soLuong, donGia, p[5], p[6],
                    ngayNhap, namXuatBan, p[9]);
        }
        if (p[0].equals("TK")) {
            return new SachThamKhao(p[1], p[2], soLuong, donGia, p[5], p[6],
                    ngayNhap, namXuatBan, Double.parseDouble(p[9]));
        }
        throw new IllegalArgumentException("Loai sach khong hop le: " + p[0]);
    }
}