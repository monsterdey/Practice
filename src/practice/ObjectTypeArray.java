package practice;

import java.util.Arrays;

public class ObjectTypeArray {
    public static void main(String[] args) {


        Object a[] = new Object[5];

        a[0] = 100;
        a[1] = "Welcome";
        a[2]= "W";
        a[3] =true;
        a[4] = 10.25;

        System.out.println(Arrays.toString(a));
    }
}
