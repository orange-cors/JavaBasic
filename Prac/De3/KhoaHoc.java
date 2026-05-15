package Prac.De3;

import java.util.Scanner;

public class KhoaHoc {
    String maKH;
    String tenKH;
    String giangVien;

    static Scanner sc = new Scanner(System.in);

    

    public KhoaHoc() {
    }

    public KhoaHoc(String maKH, String tenKH, String giangVien) {
        this.maKH = maKH;
        this.tenKH = tenKH;
        this.giangVien = giangVien;
    }

    void nhap(){
        System.out.println("Nhap maKH: ");
        maKH = sc.nextLine();
        System.out.println("Nhap tenKH: ");
        tenKH = sc.nextLine();
        System.out.println("Nhap giangVien: ");
        giangVien = sc.nextLine();
    }

    void xuat(){
        System.out.printf("%-7s %-10s %-10s", maKH, tenKH, giangVien);
    }
}
