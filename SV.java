import java.io.*;
import java.util.*;


abstract class SinhVien {
    private String maSV;
    private String hoTen;
    private String khoi;
    private double diemTB;

    public SinhVien() {}

    public SinhVien(String maSV, String hoTen, String khoi, double diemTB) {
        this.maSV = maSV;
        this.hoTen = hoTen;
        this.khoi = khoi;
        this.diemTB = diemTB;
    }

    public String getMaSV() { return maSV; }
    public String getHoTen() { return hoTen; }
    public String getKhoi() { return khoi; }
    public double getDiemTB() { return diemTB; }

    public void setMaSV(String maSV) { this.maSV = maSV; }
    public void setHoTen(String hoTen) { this.hoTen = hoTen; }
    public void setKhoi(String khoi) { this.khoi = khoi; }
    public void setDiemTB(double diemTB) { this.diemTB = diemTB; }

    public abstract String xetHocBong();

    @Override
    public String toString() {
        return "MaSV: " + maSV + ", HoTen: " + hoTen + ", Khoi: " + khoi + ", DiemTB: " + diemTB;
    }
}
class SinhVienKeToan extends SinhVien {
    private double diemTin;

    public SinhVienKeToan() {}

    public SinhVienKeToan(String maSV, String hoTen, String khoi, double diemTB, double diemTin) {
        super(maSV, hoTen, khoi, diemTB);
        this.diemTin = diemTin;
    }

    public double getDiemTin() { return diemTin; }
    public void setDiemTin(double diemTin) { this.diemTin = diemTin; }

    @Override
    public String xetHocBong() {
        if (getDiemTB() >= 9.0 && diemTin >= 9.5) return "Dat";
        return "Khong dat";
    }

    @Override
    public String toString() {
        return super.toString() + ", DiemTin: " + diemTin + ", HocBong: " + xetHocBong();
    }
}
class SinhVienLuat extends SinhVien {
    private int diemToeic;

    public SinhVienLuat() {}

    public SinhVienLuat(String maSV, String hoTen, String khoi, double diemTB, int diemToeic) {
        super(maSV, hoTen, khoi, diemTB);
        this.diemToeic = diemToeic;
    }

    public int getDiemToeic() { return diemToeic; }
    public void setDiemToeic(int diemToeic) { this.diemToeic = diemToeic; }

    @Override
    public String xetHocBong() {
        if (getDiemTB() >= 9.0 && diemToeic >= 700) return "Dat";
        return "Khong dat";
    }

    @Override
    public String toString() {
        return super.toString() + ", Toeic: " + diemToeic + ", HocBong: " + xetHocBong();
    }
}
class DanhSachSV {
    private List<SinhVien> ds = new ArrayList<>();

    
    public void docFile(String filename) throws IOException {
        BufferedReader br = new BufferedReader(new FileReader(filename));
        String line;
        while ((line = br.readLine()) != null) {
            String[] parts = line.split(",");
            if (parts[2].equalsIgnoreCase("KeToan")) {
                ds.add(new SinhVienKeToan(parts[0], parts[1], parts[2],
                        Double.parseDouble(parts[3]), Double.parseDouble(parts[4])));
            } else if (parts[2].equalsIgnoreCase("Luat")) {
                ds.add(new SinhVienLuat(parts[0], parts[1], parts[2],
                        Double.parseDouble(parts[3]), Integer.parseInt(parts[4])));
            }
        }
        br.close();
    }

    
    public void ghiFile(String filename) throws IOException {
        BufferedWriter bw = new BufferedWriter(new FileWriter(filename));
        for (SinhVien sv : ds) {
            bw.write(sv.toString());
            bw.newLine();
        }
        bw.close();
    }


    public void inHocBong() {
        for (SinhVien sv : ds) {
            if (sv.xetHocBong().equals("Dat")) {
                System.out.println(sv);
            }
        }
    }

  
    public void timTheoMa(String ma) {
        for (SinhVien sv : ds) {
            if (sv.getMaSV().equals(ma)) {
                System.out.println(sv);
                return;
            }
        }
        System.out.println("Khong tim thay sinh vien co ma " + ma);
    }

    
    public void xoaSVYeu() {
        ds.removeIf(sv -> sv.getDiemTB() < 5.5);
    }

    public void themSV(SinhVien sv) {
        ds.add(sv);
    }

    public void inDS() {
        for (SinhVien sv : ds) {
            System.out.println(sv);
        }
    }
}


public class Main {
    public static void main(String[] args) throws IOException {
        DanhSachSV dssv = new DanhSachSV();

        // Them SV
        dssv.themSV(new SinhVienKeToan("KT01", "Nguyen Van A", "KeToan", 9.2, 9.7));
        dssv.themSV(new SinhVienLuat("L01", "Tran Thi B", "Luat", 8.5, 800));
        dssv.themSV(new SinhVienLuat("L02", "Le Van C", "Luat", 9.1, 750));
        dssv.themSV(new SinhVienKeToan("KT02", "Pham Van D", "KeToan", 4.5, 5.0));

        System.out.println("Danh sach SV:");
        dssv.inDS();

        System.out.println("\nSV duoc hoc bong:");
        dssv.inHocBong();

        System.out.println("\nTim theo ma SV L02:");
        dssv.timTheoMa("L02");

        System.out.println("\nXoa SV co diemTB < 5.5...");
        dssv.xoaSVYeu();
        dssv.inDS();

        
        dssv.ghiFile("output.txt");
    }
}
