package Prac2.De1;

public class SinhVien {
    private String maSV;
    private String tenSV;
    private double diemTB;
    
    public SinhVien() {
    }

    public SinhVien(String maSV, String tenSV, double diemTB) throws Exception{
        if(diemTB<0||diemTB>10){
            throw new Exception("Diem khong hop le!");
        }
        this.maSV = maSV;
        this.tenSV = tenSV;
        this.diemTB = diemTB;
    }

    public String getMaSV() {
        return maSV;
    }

    public void setMaSV(String maSV) {
        this.maSV = maSV;
    }

    public String getTenSV() {
        return tenSV;
    }

    public void setTenSV(String tenSV) {
        this.tenSV = tenSV;
    }

    public double getDiemTB() {
        return diemTB;
    }

    public void setDiemTB(double diemTB) throws Exception{
        if(diemTB<0||diemTB>10){
            throw new Exception("Diem khong hop le!");
        }
        this.diemTB = diemTB;
    }

    @Override
    public String toString() {
        return "SinhVien [maSV=" + maSV + ", tenSV=" + tenSV + ", diemTB=" + diemTB + "]";
    }
    
}