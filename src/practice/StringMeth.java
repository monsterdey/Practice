package practice;

import javax.sound.midi.Soundbank;
import java.sql.SQLOutput;
import java.util.Arrays;
import java.util.Locale;

public class StringMeth {

    public static void main(String[] args) {

        String s1 = "welcome";
        String s2 = "to";
        String s3 = "paradise";

        //concat

        System.out.println(s1.concat(s2).concat(s3));

        //trim

        System.out.println("before trim "+s1.length());

        String s4 = s1.trim();

        System.out.println("After Trim "+s4.length());

        //charAt

        System.out.println("char in 4th position of paradise -> "+s3.charAt(3));

        //contains

        System.out.println("does it contain the term 'par' "+s3.contains("par"));
        System.out.println("does it contain the term 'Dise' "+s3.contains("Dise"));

        //equal method

        System.out.println("is it equal: "+s1.equals(s2));

        //equals even if case sensitive

        System.out.println("is it equal: "+s1.equalsIgnoreCase(s2));

        //replace method

        System.out.println("replaces s3: "+s3.replace('a','e'));

        System.out.println("before replace: "+s1+" "+s2+" "+s3);

        String s5 = s3.replace("paradise","hell");

        System.out.println("after replace: "+s1+" "+s2+" "+s5);

        //replace method another example

        String t1 = "how you doing!!";
        System.out.println(t1);
        System.out.println("replace the above word (doing) -> do : "+t1.replace("doing","do"));

        //substring

        System.out.println("substring example: "+s3.substring(0,4));

        //uppercase and lowercase strings

        System.out.println("write paradise in uppercase: "+s3.toUpperCase());
        System.out.println("write paradise in uppercase: "+s3.toLowerCase());

        //split String

        String t2 = "sd@gmail.com";

        String t3[] = t2.split("@");
        System.out.println("1st part of the split: "+t3[0]);
        System.out.println("2nd part of the split: "+t3[1]);

        //another replace that we use in automation mostly, replace the $ and ","
        String amount = "$4,28,23";
        System.out.println("before replace: "+amount);
        System.out.println("after replace: "+amount.replace("$"," ").replace(","," "));

        //split larger String
        String s = "abc,123@xyz";

        String firstString = s.split(",")[0];
        String secondString = s.split(",")[1].split("@")[0];
        String thirdString = s.split(",")[1].split("@")[1];

        System.out.println(firstString+secondString+thirdString);


        //splitting and putting commas

        s1= "abc 123 xyz";
        System.out.println("before splitting: "+s1);

        String ar[] = s1.split(" ");

        System.out.println("After splitting: "+ Arrays.toString(ar));

        //use two methods in one string

        String name = "John Kennedy";
        System.out.println(name.toLowerCase().contains("john"));

        // charat

        System.out.println("3rd letter of John is : "+name.charAt(2));

    }
}
