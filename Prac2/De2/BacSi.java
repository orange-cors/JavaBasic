package Prac2.De2;

import java.util.Scanner;

public abstract class BacSi{
    private String maBS;
    private String hoTen;
    private String diaChi;

    static Scanner sc = new Scanner(System.in);
    
    public BacSi() {
    }

    public BacSi(String maBS, String hoTen, String diaChi){
        this.maBS = maBS;
        this.hoTen = hoTen;
        this.diaChi = diaChi;
    }

    public String getMaBS() {
        return maBS;
    }

    public void setMaBS(String maBS) {
        this.maBS = maBS;
    }

    public String getHoTen() {
        return hoTen;
    }

    public void setHoTen(String hoTen){
        this.hoTen = hoTen;
    }

    public String getDiaChi() {
        return diaChi;
    }

    public void setDiaChi(String diaChi) {
        this.diaChi = diaChi;
    }

    public void nhap(){
        System.out.print("Nhap maBS: ");
        this.maBS = sc.nextLine();
        System.out.print("\nNhap hoTen: ");
        this.hoTen = sc.nextLine();
        System.out.print("\nNhap diaChi: ");
        this.diaChi = sc.nextLine();
    }

    public void xuat(){
        System.out.printf("%.5s %.5s %.5s", maBS, hoTen, diaChi);
    }

    public abstract double tinhLuong();
}
