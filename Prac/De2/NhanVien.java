package Prac.De2;

import java.util.Scanner;

public abstract class NhanVien {
    private String maNV;
    private String hoTen;
    private String phongBan;

    static Scanner sc = new Scanner(System.in);

    public NhanVien() {
    }
    public NhanVien(String maNV, String hoTen, String phongBan) {
        this.maNV = maNV;
        this.hoTen = hoTen;
        this.phongBan = phongBan;
    }

    public void nhap(){
        System.out.print("Nhap maNV: ");
        maNV = sc.nextLine();
        System.out.print("Nhap hoTen: ");
        hoTen = sc.nextLine();
        System.out.print("Nhap phongBan: ");
        phongBan = sc.nextLine();
    }
    
    public void xuat() {
        System.out.printf("%-10s %-20s %-10s", maNV , hoTen, phongBan);
    }

    public abstract double tinhLuong();
    
    public String getHoTen() {
        return hoTen;
    }

    

}
