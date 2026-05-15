package Day5;

import java.util.ArrayList;

public class test {
    public static void main(String[] args) {
        ArrayList<Integer> ls = new ArrayList<>();

        ls.add(12);
        ls.add(8);
        ls.add(9);
        ls.add(3);

        for(int x: ls){
            System.out.print(x+" ");
        }System.out.println();

        for(int i = 0;i<3;i++){
            for(int j = 0 ;j<3-i;j++){
                if(ls.get(j)>ls.get(j+1)){
                    int tmp = ls.get(j);
                    ls.set(j, ls.get(j+1));
                    ls.set(j+1, tmp);
                }
            }
        }

        for(int x: ls){
            System.out.print(x+" ");
        }System.out.println();
    }
}
