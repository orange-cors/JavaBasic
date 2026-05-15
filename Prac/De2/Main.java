package Prac.De2;

import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    static Scanner sc = new Scanner(System.in);
    public static void main(String[] args) {
        ArrayList<NhanVienVanPhong> list = new ArrayList<>();
        

        list.add(new NhanVienVanPhong("NV01","An","IT",150,20));
        list.add(new NhanVienVanPhong("NV02","Binh","HelpDesk",100,22));
        list.add(new NhanVienVanPhong("NV03","Duong","Sel",200,25));

        System.out.printf("%-10s %-20s %-10s %-10s %-10s %-10s\n", "maNV", "hoTen", "phongBan", "luongCoBan", "soNgayLamViec", "Luong");
        for(NhanVienVanPhong x : list){
            x.xuat();
        }

        System.out.println("Menu\n 1.Hiển thị danh sách nhân viên\n 2.Thêm nhân viên\n 3.Tìm kiếm theo tên\n 4.Thoát\n");
        int chosen;
        do{
            System.out.print("Chon yeu cau: ");
            chosen = sc.nextInt();
            switch (chosen) {
                case 1:
                    System.out.printf("%-10s %-20s %-10s %-10s %-10s %-10s\n", "maNV", "hoTen", "phongBan", "luongCoBan", "soNgayLamViec", "Luong");
                    for(NhanVienVanPhong x : list){
                        x.xuat();
                    }
                    break;
            
                case 2:
                    NhanVienVanPhong a = new NhanVienVanPhong("NV05","Anh","ITs",140,30);
                    list.add(a);
                    break;

                case 3:
                    String name;
                    System.out.print("Nhap ten NV can tim: ");
                    sc.nextLine();
                    name = sc.nextLine();
                    for(NhanVienVanPhong x : list){
                        if(x.getHoTen().equalsIgnoreCase(name)){
                            x.xuat();
                            break;
                        }
                    }
                    break;

                case 4:
                    return;
            }
        }while(chosen!=4);
    }
}
