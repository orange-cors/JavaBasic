package Prac2.De2;

public class BacSiThuong extends BacSi{
    private int soBN;

    public BacSiThuong(){
        super();
    }

    public BacSiThuong(String maBS, String hoTen, String diaChi, int soBN) {
        super(maBS, hoTen, diaChi);
        this.soBN = soBN;
    }

    @Override
    public void nhap(){
        super.nhap();
        System.out.print("\nNhap soBN: ");
        this.soBN = sc.nextInt();
    }

    @Override
    public void xuat(){
        System.out.print("Bac si thuong: ");
        super.xuat();
        System.out.printf(" %.5s ", soBN);
    }

    @Override
    public double tinhLuong(){
        return soBN * 50;
    }

    public int getSoBN() {
        return soBN;
    }

    public void setSoBN(int soBN) {
        this.soBN = soBN;
    }
}
