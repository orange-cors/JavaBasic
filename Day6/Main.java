package Day6;
import java.io.*;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Nhap ten: ");
        String ten = sc.nextLine();

        try {

            BufferedWriter bw = new BufferedWriter(
                    new FileWriter("data.txt"));

            bw.write(ten);

            bw.close();

            BufferedReader br = new BufferedReader(
                    new FileReader("data.txt"));

            String line;

            while ((line = br.readLine()) != null) {
                System.out.println("Du lieu: " + line);
            }

            br.close();
            sc.close();

        } catch (IOException e) {
            System.out.println("Loi file");
        }
    }
}