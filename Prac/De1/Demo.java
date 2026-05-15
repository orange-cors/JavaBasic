package Prac.De1;

import java.util.ArrayList;

public class Demo {
    public static void main(String[] args) {
        MonHocCtr ctr = new MonHocCtr();
        

        ctr.fakeData();
        System.out.println("Default list: ");
        ctr.getData(ctr.list);

        MonHoc m = new MonHoc("MH004", ".ASPNet", 3);
        ctr.editData(m);
        System.out.println("After edit list: ");
        ctr.getData(ctr.list);

        System.out.println("Max list: ");
        ArrayList<MonHoc> maxElem = ctr.findMax();
        ctr.getData(maxElem);

        ctr.sortData();
        ctr.getData(ctr.list);
    }
}
