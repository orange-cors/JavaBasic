package Day4;

import java.io.IOException;
import java.io.RandomAccessFile;
import java.util.Scanner;

public class QuanLySinhVienRAF {

    static final String FILE_NAME = "Data.dat";

    // Kích thước cố định cho mỗi bản ghi
    // maSV: 10 ký tự = 20 byte
    // hoTen: 30 ký tự = 60 byte
    // namSinh: 4 byte
    // diemTB: 8 byte
    static final int RECORD_SIZE = 20 + 60 + 4 + 8;

    public static void writeFixedString(RandomAccessFile raf, String s, int length) throws IOException {
        StringBuilder sb = new StringBuilder(s);

        if (sb.length() > length) {
            sb.setLength(length);
        }

        while (sb.length() < length) {
            sb.append(' ');
        }

        raf.writeChars(sb.toString());
    }

    public static String readFixedString(RandomAccessFile raf, int length) throws IOException {
        char[] chars = new char[length];

        for (int i = 0; i < length; i++) {
            chars[i] = raf.readChar();
        }

        return new String(chars).trim();
    }

    public static void ghiSinhVien(RandomAccessFile raf, SinhVien sv) throws IOException {
        writeFixedString(raf, sv.maSV, 10);
        writeFixedString(raf, sv.hoTen, 30);
        raf.writeInt(sv.namSinh);
        raf.writeDouble(sv.diemTB);
    }

    public static SinhVien docSinhVien(RandomAccessFile raf) throws IOException {
        String maSV = readFixedString(raf, 10);
        String hoTen = readFixedString(raf, 30);
        int namSinh = raf.readInt();
        double diemTB = raf.readDouble();

        return new SinhVien(maSV, hoTen, namSinh, diemTB);
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        try {
            RandomAccessFile raf = new RandomAccessFile(FILE_NAME, "rw");

            System.out.print("Nhap so luong sinh vien: ");
            int n = Integer.parseInt(sc.nextLine());

            // Ghi danh sách sinh viên vào file
            for (int i = 0; i < n; i++) {
                System.out.println("\nSinh vien thu " + (i + 1));

                System.out.print("Ma SV: ");
                String ma = sc.nextLine();

                System.out.print("Ho ten: ");
                String ten = sc.nextLine();

                System.out.print("Nam sinh: ");
                int ns = Integer.parseInt(sc.nextLine());

                System.out.print("Diem trung binh: ");
                double dtb = Double.parseDouble(sc.nextLine());

                SinhVien sv = new SinhVien(ma, ten, ns, dtb);
                ghiSinhVien(raf, sv);
            }

            System.out.println("\n=== DANH SACH SINH VIEN ===");

            raf.seek(0);
            int soLuong = (int) (raf.length() / RECORD_SIZE);

            for (int i = 0; i < soLuong; i++) {
                SinhVien sv = docSinhVien(raf);
                System.out.println(
                        (i + 1) + ". " +
                        sv.maSV + " - " +
                        sv.hoTen + " - " +
                        sv.namSinh + " - DTB: " +
                        sv.diemTB);
            }

            // Truy xuất ngẫu nhiên: đọc sinh viên thứ k
            System.out.print("\nNhap vi tri sinh vien can xem (1 -> " + soLuong + "): ");
            int k = Integer.parseInt(sc.nextLine());

            if (k >= 1 && k <= soLuong) {
                raf.seek((k - 1) * RECORD_SIZE);
                SinhVien sv = docSinhVien(raf);

                System.out.println("\nThong tin sinh vien thu " + k + ":");
                System.out.println("Ma SV: " + sv.maSV);
                System.out.println("Ho ten: " + sv.hoTen);
                System.out.println("Nam sinh: " + sv.namSinh);
                System.out.println("Diem TB: " + sv.diemTB);
            } else {
                System.out.println("Vi tri khong hop le.");
            }

            // Cập nhật điểm của sinh viên bất kỳ
            System.out.print("\nNhap vi tri sinh vien can sua diem: ");
            int pos = Integer.parseInt(sc.nextLine());

            if (pos >= 1 && pos <= soLuong) {
                System.out.print("Nhap diem moi: ");
                double diemMoi = Double.parseDouble(sc.nextLine());

                raf.seek((pos - 1) * RECORD_SIZE);
                SinhVien sv = docSinhVien(raf);

                sv.diemTB = diemMoi;

                raf.seek((pos - 1) * RECORD_SIZE);
                ghiSinhVien(raf, sv);

                System.out.println("Cap nhat thanh cong.");
            } else {
                System.out.println("Vi tri khong hop le.");
            }

            System.out.println("\n=== DANH SACH SAU KHI CAP NHAT ===");
            raf.seek(0);

            for (int i = 0; i < soLuong; i++) {
                SinhVien sv = docSinhVien(raf);
                System.out.println(
                        (i + 1) + ". " +
                        sv.maSV + " - " +
                        sv.hoTen + " - " +
                        sv.namSinh + " - DTB: " +
                        sv.diemTB);
            }

            raf.close();
        } catch (IOException e) {
            System.out.println("Loi file: " + e.getMessage());
        }
        sc.close();
    }
}
