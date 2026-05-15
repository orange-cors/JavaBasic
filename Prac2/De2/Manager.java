package Prac2.De2;

import java.util.Scanner;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.util.ArrayList;

public class Manager{
    ArrayList<BacSi> list = new ArrayList<>();
    static Scanner sc = new Scanner(System.in);

    public void add(BacSi m){
        list.add(m);
    }

    public void themBS(BacSi bs){
        for(BacSi x : list){
            if(x.getMaBS().equalsIgnoreCase(bs.getMaBS())){
                System.out.println("MaBs da ton tai!");
                return;
            }
        }list.add(bs);
        System.out.println("Them thanh cong!");
    }

    public void hienThi(){
        for(BacSi x : list){
            x.xuat();
            System.out.println();
        }
    }

    public void xoa(){
        System.out.print("Nhap maBS can xoa: ");
        String key = sc.nextLine();
        boolean found = false;
        for(BacSi x : list){
            if(x.getMaBS().equalsIgnoreCase(key)){
                found = true;
                list.remove(x);
                break;
            }
        }
        if(!found){
            System.out.println("Khong tim thay!");
        }else{
            System.out.println("Xoa thanh cong!");
        }
    }

    public double tinhTongLuong(){
        double tong = 0;
        for(BacSi x : list){
            tong += x.tinhLuong();
        }return tong;
    }

    public void ghiFile(){
        try{
            BufferedWriter bw = new BufferedWriter(new FileWriter("bacsi.txt"));

            for(BacSi bs : list){
                if(bs instanceof BacSiThuong){
                    BacSiThuong x = (BacSiThuong) bs;
                    bw.write("Thuong," + x.getMaBS() + "," + x.getHoTen() + "," + x.getDiaChi() + "," + x.getSoBN());
                }
                else{
                    BacSiChuyenKhoa x = (BacSiChuyenKhoa) bs;
                    bw.write("Chuyen khoa," + x.getMaBS() + "," + x.getHoTen() + "," + x.getDiaChi() + "," + x.getSoCa());
                }
                bw.newLine();
            }
            System.out.println("Ghi file thanh cong!");
            bw.close();
        }catch(Exception e){
            System.out.println(e.getMessage());
        }
    }

    public void docFile(){
        try{
            BufferedReader br = new BufferedReader(new FileReader("bacsi.txt"));

            String line;
            list.clear();

            while((line=br.readLine())!=null){
                String []p = line.split(",");

                String loai = p[0];
                String ma = p[1];
                String dc = p[3];
                String ten = p[2];

                if(loai.equalsIgnoreCase("Thuong")){
                    int soBN = Integer.parseInt(p[4]);
                    list.add(new BacSiThuong(ma, ten, dc, soBN));
                }else{
                    int soCa = Integer.parseInt(p[4]);
                    list.add(new BacSiChuyenKhoa(ma, ten, dc, soCa));
                }
            }
            System.out.println("Doc file thanh cong!");
            br.close();
        }catch(Exception e){
        }
    }
}
