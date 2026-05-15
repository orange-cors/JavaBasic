package Prac2.De1;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.util.ArrayList;
import java.util.Scanner;

public class QuanLySinhVien implements IFile {
    ArrayList<SinhVien> list = new ArrayList<>();
    Scanner sc = new Scanner(System.in);

    public void add(SinhVien m){
        list.add(m);
    }

    public void hienThi(){
        if(list.isEmpty()){
            System.out.println("Danh sach trong!");
        }
        for(SinhVien sv : list){
            System.out.println(sv);
        }
    }

    public void timSV(){
        System.out.print("Nhap maSV can tim: ");
        String key = sc.nextLine();
        boolean found = false;

        if(list.isEmpty()){
            System.out.println("Danh sach trong!");
            return;
        }

        for(SinhVien sv : list){
            if(sv.getMaSV().equalsIgnoreCase(key)){
                found = true;
                System.out.println("Tim thay sv!");
                System.out.println(sv);
                return;
            }
        }
        if(!found){
            System.out.println("Khong tim thay sv!");
        }
    }

    @Override
    public void writeFile(){
        try{
            BufferedWriter bw = new BufferedWriter(new FileWriter("sinhvien.txt"));

            for(SinhVien sv : list){
                bw.write(sv.getMaSV() + "," + sv.getTenSV() + "," + sv.getDiemTB());
                bw.newLine();
            }

            bw.close();
            System.out.println("Ghi file thanh cong!");

        }catch(Exception e){
            System.out.print("Loi ghi file!");
        }
        
    }

    @Override
    public void readFile() {

        try (BufferedReader br = new BufferedReader(
                new FileReader("sinhvien.txt"))) {

            String line;

            list.clear();

            while ((line = br.readLine()) != null) {

                String[] data = line.split(",");

                list.add(new SinhVien(
                        data[0],
                        data[1],
                        Double.parseDouble(data[2])
                ));
            }

            System.out.println("Doc file thanh cong!");

        } catch (Exception e) {

            System.out.println(e.getMessage());
        }
    }
}