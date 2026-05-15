package Prac.De1;
import java.util.ArrayList;

public class MonHocCtr implements InputOutput {
    ArrayList<MonHoc> list = new ArrayList<>();

    @Override
    public void fakeData(){
        list.add(new MonHoc("MH001", ".NET", 3));
        list.add(new MonHoc("MH002", "HTCSDL", 4));
        list.add(new MonHoc("MH003", "AOA", 2));
    }

    @Override
    public void getData(ArrayList<MonHoc> arr){
        MonHoc.outTitle();
        for(MonHoc x : arr){
            x.outData();
        }
    }

    @Override
    public void editData(MonHoc c){
        boolean found = false;
        for(MonHoc x : list){
            if(x.maMH.equalsIgnoreCase(c.maMH)){
                x.tenMH = c.tenMH;
                x.soTC = c.soTC;
                found = true;
                break;
            }
        }if(!found){
            System.out.println("Khong tim thay mon hoc!");
        }
    }

    @Override
    public ArrayList<MonHoc> findMax(){
        ArrayList<MonHoc> maxElem = new ArrayList<>();
        int max = -1;

        for(MonHoc x : list){
            if(x.soTC>max){
                max = x.soTC;
            }
        }

        for(MonHoc x : list){
            if(x.soTC==max){
                maxElem.add(x);
            }
        }

        return maxElem;
    }

    @Override
    public void sortData(){
        list.sort((a, b) -> b.soTC - a.soTC);
    }
}
