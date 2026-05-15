package Day2;

import java.util.Arrays;

public class StringSample {
    public static void main(String[] args) {
        String str1 = "Cộng hòa xã hội  chủ nghĩa Việt Nam";
        System.out.println(str1);

        char[] chars = {'d','s','c','-','w','8','0'};
        String str2 = String.valueOf(chars);
        System.out.println(str2);

        String[] str3 = str1.split(" ");
        System.out.println(Arrays.toString(str3));

        String str4 = String.join("-", str3);
        System.out.println(str4);

        String str5 = "abc";
        String str6 = "abc";
        System.out.println(str5 == str6);
        System.out.println(str5.equals(str6));

        String str7 = new String("abc");
        System.out.println(str5 == str7);
        System.out.println(str5.equals(str7));     
    }
}
