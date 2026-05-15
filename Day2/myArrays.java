package Day2;
import java.util.Arrays;
import java.util.Scanner;

class myArrays{
    static Scanner sc = new Scanner(System.in);

    static void myArray(int []arr, int n){
        for(int i = 0;i<n;i++){
            arr[i] = (int)(Math.random()*10);
        }
    }

    static void display(int arr[], int n){
        for(int i = 0 ;i<n;i++){
            System.out.print(arr[i] + " ");
        }
        System.out.println();
    }
    public static void main(String[] args) {
        //1-dimensional array
        int n;
        System.out.print("Nhap n: ");
        n = sc.nextInt();

        int arr[] = new int[n];
        myArray(arr, n);
        display(arr, n);

        int arrs[] = Arrays.copyOf(arr, n);
        Arrays.sort(arrs);
        System.out.println(Arrays.toString(arrs));

        Integer[] ARRS = new Integer[n];
        Arrays.setAll(ARRS, i -> arr[i]);

        for(int value : ARRS){
            System.out.print(value + " ");
        }System.out.println();

        //n-dimensional array
        int arrInt1[] = new int[n];
        myArray(arrInt1, n);
        int arrInt2[] = new int[n];
        myArray(arrInt2, n);

        int arrInt[][] = {arrInt1, arrInt2};
        System.out.println(Arrays.deepToString(arrInt));
    }
}