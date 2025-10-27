package practice;

import java.util.Arrays;

public class StringReverse {

    public static void main(String[] args) {

        String s = "Saikat";
        String rev = "";

            //method1 using length() and charAt()

        for (int i=s.length()-1;i>=0;i--)
        {
            rev=rev+s.charAt(i);
        }

        System.out.println(rev);


        /*
        // Method2 using String to Array (used the method toCharArray())

        char a[] = s.toCharArray();
        //System.out.println(Arrays.toString(a));

        for(int i=a.length-1;i>=0;i--)
        {
            rev=rev+a[i];
        }

        System.out.println(rev);
    */

        //stringbuffer and string builder method has reverse method inbuild
        StringBuffer sb = new StringBuffer("welcome");
        System.out.println(sb.reverse());

        StringBuilder sbe = new StringBuilder("welcome");
        System.out.println(sbe.reverse());
    }


}
