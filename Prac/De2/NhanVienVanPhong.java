package Prac.De2;
import java.util.Scanner;

public class NhanVienVanPhong extends NhanVien {

    private double luongCoBan;
    private int soNgayLamViec;

    static Scanner sc = new Scanner(System.in);
    
    public NhanVienVanPhong() {
    }

    public NhanVienVanPhong(String maNV, String hoTen, String phongBan, double luongCoBan, int soNgayLamViec) {
        super(maNV, hoTen, phongBan);
        this.luongCoBan = luongCoBan;
        this.soNgayLamViec = soNgayLamViec;
    }

    @Override
    public double tinhLuong(){
        return luongCoBan*soNgayLamViec;
    }

    @Override
    public void nhap(){
        super.nhap();
        System.out.print("Nhap luongCoBan: ");
        luongCoBan = sc.nextDouble();
        System.out.print("Nhap soNgayLamViec: ");
        soNgayLamViec = sc.nextInt();
    }

    @Override
    public void xuat() {
        super.xuat();
        System.out.printf("%-10.2f %-10d %-10.2f\n", luongCoBan , soNgayLamViec, tinhLuong());
    }

    

}
