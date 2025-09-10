import java.util.*;

class TaiKhoan {
    private String soTaiKhoan;
    private String tenChuTaiKhoan;
    private double soDu;
    private static double laiSuat = 0.05; // 5%

    public TaiKhoan(String soTaiKhoan, String tenChuTaiKhoan, double soDu) {
        this.soTaiKhoan = soTaiKhoan;
        this.tenChuTaiKhoan = tenChuTaiKhoan;
        this.soDu = soDu;
    }

    public void napTien(double soTien) {
        if (soTien > 0) {
            soDu += soTien;
            System.out.println("Nạp thành công " + soTien + " vào tài khoản " + soTaiKhoan);
        }
    }

    public void rutTien(double soTien) {
        if (soTien > 0 && soTien <= soDu) {
            soDu -= soTien;
            System.out.println("Rút thành công " + soTien + " từ tài khoản " + soTaiKhoan);
        } else {
            System.out.println("Số dư không đủ để rút!");
        }
    }

    public void tinhLaiMotThang() {
        double lai = soDu * laiSuat / 12;
        soDu += lai;
    }

    public void hienThiThongTin() {
        System.out.println("Số TK: " + soTaiKhoan + " | Chủ TK: " + tenChuTaiKhoan + " | Số dư: " + soDu);
    }

    public static void thayDoiLaiSuat(double ls) {
        laiSuat = ls;
    }

    public double getSoDu() {
        return soDu;
    }

    public String getSoTaiKhoan() {
        return soTaiKhoan;
    }
}

class QuanLyTaiKhoan {
    public static void main(String[] args) {
        ArrayList<TaiKhoan> danhSach = new ArrayList<>();
        danhSach.add(new TaiKhoan("001", "Nguyen Van A", 5000));
        danhSach.add(new TaiKhoan("002", "Tran Thi B", 8000));
        danhSach.add(new TaiKhoan("003", "Le Van C", 3000));

        danhSach.get(0).napTien(2000);
        danhSach.get(1).rutTien(1000);

        for (TaiKhoan tk : danhSach) {
            tk.tinhLaiMotThang();
        }

        System.out.println("Danh sách tài khoản sau khi xử lý:");
        for (TaiKhoan tk : danhSach) {
            tk.hienThiThongTin();
        }

        String soTKCanTim = "002";
        System.out.println("Tìm kiếm tài khoản có số TK = " + soTKCanTim);
        for (TaiKhoan tk : danhSach) {
            if (tk.getSoTaiKhoan().equals(soTKCanTim)) {
                tk.hienThiThongTin();
            }
        }

        danhSach.sort((a, b) -> Double.compare(b.getSoDu(), a.getSoDu()));

        System.out.println("Danh sách sau khi sắp xếp theo số dư giảm dần:");
        for (TaiKhoan tk : danhSach) {
            tk.hienThiThongTin();
        }
    }
}
