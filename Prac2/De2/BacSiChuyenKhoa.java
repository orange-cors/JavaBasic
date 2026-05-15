package Prac2.De2;

public class BacSiChuyenKhoa extends BacSi{
    private int soCa;

    public BacSiChuyenKhoa() {
        super();
    }

    public BacSiChuyenKhoa(String maBS, String hoTen, String diaChi, int soCa) {
        super(maBS, hoTen, diaChi);
        this.soCa = soCa;
    }

    @Override
    public void nhap(){
        super.nhap();
        System.out.print("\nNhap soCa: ");
        this.soCa = sc.nextInt();
    }

    public int getSoCa() {
        return soCa;
    }

    public void setSoCa(int soCa) {
        this.soCa = soCa;
    }

    @Override
    public void xuat(){
        System.out.print("Bac si chuyen khoa: ");
        super.xuat();
        System.out.printf(" %.5s ", soCa);
    }

    @Override
    public double tinhLuong(){
        return soCa * 200;
    }
}
