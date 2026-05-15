package Prac2.De2;
import java.util.Scanner;

public class Main {
    static Scanner sc = new Scanner(System.in);
    public static void main(String[] args) {
        Manager mg = new Manager();
        mg.docFile();
        mg.add(new BacSiThuong("MS01", "Luyen", "HCM", 12));
        mg.add(new BacSiChuyenKhoa("MS02", "Luyen", "HCM", 15));
        mg.add(new BacSiThuong("MS03", "Luyen", "HCM", 22));
        mg.add(new BacSiChuyenKhoa("MS04", "Luyen", "HCM", 31));
        mg.add(new BacSiThuong("MS05", "Luyen", "HCM", 13));
            int choice = 0;
            do{
                System.out.println("\n===== MENU =====");
                System.out.println("1. Thêm bác sĩ thường");
                System.out.println("2. Thêm bác sĩ chuyên khoa");
                System.out.println("3. Hiển thị danh sách");
                System.out.println("4. Xóa theo mã");
                System.out.println("5. Tính tổng lương");
                System.out.println("6. Thoát");
                System.out.print("Chọn: ");
                choice = sc.nextInt();

                switch (choice) {
                    case 1:
                        BacSiThuong bst = new BacSiThuong();
                        bst.nhap();
                        mg.themBS(bst);
                        break;
                    case 2:
                        BacSiChuyenKhoa bsk = new BacSiChuyenKhoa();
                        bsk.nhap();
                        mg.themBS(bsk);
                        break;
                    case 3:
                        mg.hienThi();
                        break;
                    case 4:
                        mg.xoa();
                        break;
                    case 5:
                        System.out.println("Tong luong la: " + mg.tinhTongLuong());
                        break;
                    case 6:
                        mg.ghiFile();
                        return;
                    default:
                        break;
                }

            }while(choice != 6);
    }
}
