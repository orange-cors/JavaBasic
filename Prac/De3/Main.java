package Prac.De3;

import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    static Scanner sc = new Scanner(System.in);
    public static void main(String[] args) {
        ArrayList<KhoaHocOnline> list = new ArrayList<>();

        list.add(new KhoaHocOnline("KH01", "Lap trinh C#", "An", 3500, 20));
        list.add(new KhoaHocOnline("KH02", "Java co ban", "Binh", 4000, 25));
        list.add(new KhoaHocOnline("KH03", "Python tu dau", "Cuong", 3000, 18));
        list.add(new KhoaHocOnline("KH04", "Web HTML CSS", "Dung", 2800, 15));
        list.add(new KhoaHocOnline("KH05", "JavaScript nang cao", "Huy", 4500, 30));

        System.out.printf("%-7s %-10s %-10s %-7s %-10s %-10s\n", "maKH", "tenKH", "giangVien", "hocPhi", "soLuongHocVien", "tinhTien");
        for(KhoaHocOnline x : list){
            x.xuat();
        }

        System.out.println("Menu\n 1.Hiển thị danh sách khóa học\n 2.Xóa khóa học\n 3.Sắp xếp theo học phí\n 4.Thoát\n");
        int chosen;
        do{
            System.out.print("Chon yeu cau: ");
            chosen = sc.nextInt();
            switch (chosen) {
                case 1:
                    System.out.printf("%-7s %-10s %-10s %-7s %-10s %-10s\n", "maKH", "tenKH", "giangVien", "hocPhi", "soLuongHocVien", "tinhTien");
                    for(KhoaHocOnline x : list){
                        x.xuat();
                    }
                    break;
            
                case 2:
                    list.removeIf(item -> item.maKH.equals("KH03"));
                    break;

                case 3:
                    list.sort((a, b) -> Double.compare(a.hocPhi , b.hocPhi));
                    break;
                case 4:
                    return;
            }
        }while(chosen!=4);
    }
}
