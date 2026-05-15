package Prac.De1;
import java.util.Scanner;

public class MonHoc {
    String maMH;
    String tenMH;
    int soTC;
    
    static Scanner sc = new Scanner(System.in);

    public MonHoc() {
    }

    public MonHoc(String maMH, String tenMH, int soTC) {
        this.maMH = maMH;
        this.tenMH = tenMH;
        this.soTC = soTC;
    }

    public void inData(){
        System.out.print("Nhap maMH: ");
        maMH = sc.nextLine();
        System.out.print("Nhap tenMH: ");
        tenMH = sc.nextLine();
        if(tenMH.isEmpty()) tenMH = "NoName";
        sc.nextLine();
        System.out.print("Nhap soTc: ");
        soTC = sc.nextInt();
    }

    public static void outTitle(){
        System.out.printf("%-10s %-20s %-5s\n", "maMH", "tenMH", "soTC");
    }

    public void outData(){
        System.out.printf("%-10s %-20s %-5d\n", maMH, tenMH, soTC);
    }
}
