package Prac2.De1;

import java.util.Scanner;

public class Main {
    public static Scanner sc = new Scanner(System.in);
    public static void main(String[] args) {
        QuanLySinhVien ql = new QuanLySinhVien();

        try{
            ql.add(new SinhVien("SV01", "Luyen", 8.5));
            ql.add(new SinhVien("SV02", "Luyen", 7.5));
            ql.add(new SinhVien("SV03", "Luyen", 9.5));
            ql.add(new SinhVien("SV04", "Luyen", 5.5));
            ql.add(new SinhVien("SV05", "Luyen", 5.55));
            ql.add(new SinhVien("SV06", "Luyen", 4.5));
            ql.add(new SinhVien("SV07", "Luyen", 6.5));
        }catch(Exception e){
            System.out.print(e.getMessage());
        }

        

        int choice = 0;
        do{
            System.out.println("-----------------Menu------------------");
            System.out.println("1. Hien thi danh sach");
            System.out.println("2. Tim sinh vien theo maSV");
            System.out.println("3. Ghi file");
            System.out.println("4. Doc file");
            System.out.println("5. Thoat");

            System.out.print("Nhap lua chon: ");
            choice = sc.nextInt();

            switch (choice) {
                case 1:
                    ql.hienThi();
                    break;
                case 2:
                    ql.timSV();
                    break;
                case 3:
                    ql.writeFile();
                    break;
                case 4:
                    ql.readFile();
                    break;
                case 5:
                    return;
                default:
                    break;
            }

        }while(choice!=5);
    }
}