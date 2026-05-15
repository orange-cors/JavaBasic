package Prac.De3;

import java.util.Scanner;

public class KhoaHocOnline extends KhoaHoc implements NhapXuat {
    double hocPhi;
    int soLuongHocVien;
    double tinhTien;
    

    static Scanner sc = new Scanner(System.in);

    public KhoaHocOnline() {
    }

    public KhoaHocOnline(String maKH, String tenKH, String giangVien, double hocPhi, int soLuongHocVien) {
        super(maKH, tenKH, giangVien);
        this.hocPhi = hocPhi;
        this.soLuongHocVien = soLuongHocVien;
    }

    double tinhTien(){
        tinhTien = hocPhi * soLuongHocVien;
        if(soLuongHocVien<25) return tinhTien;
        else{
            return tinhTien*0.9;
        }
    }

    @Override
    public void nhap(){
        super.nhap();
        System.out.println("Nhap hocPhi: ");
        hocPhi = sc.nextDouble();
        System.out.println("Nhap soLuongHocVien: ");
        soLuongHocVien = sc.nextInt();
    }

    @Override
    public void xuat(){
        super.xuat();
        System.out.printf("%-7.2f %-10d %-10.2f\n", hocPhi, soLuongHocVien, tinhTien());
    }
    
}
