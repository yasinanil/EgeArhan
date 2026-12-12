package topics;

public class C05_StringClass {

    public static void main(String[] args) {


        //length()	an int — number of characters
        String str1 = "Hello World";
        int numOfChars = str1.length();
        System.out.println(numOfChars);

        //substring(beginIndex)	a String from beginIndex to the end
        String ss1 = str1.substring(6);
        System.out.println("ss1 = " + ss1);
        System.out.println(str1.substring(7));

        //Type code to get the last character of a string:
        System.out.println(str1.substring(10));//Hard codding: Code should not be dependent to the data.
        int lastCharactersIndex = str1.length() - 1;
        System.out.println(str1.substring(lastCharactersIndex));//Dynamic code: Code should not be dependent to the data.

        //substring(beginIndex, endIndex)	a String from beginIndex up to, but not including, endIndex
        String str2 = "I love Java";
        System.out.println(str2.substring(2, 6));

        //Type code to get the fist character from a string:
        System.out.println(str2.substring(0, 1));
        System.out.println("Hello".substring(0, 1));
        //System.out.println(str1.substring(0, -1));//StringIndexOutOfBoundsException
        //System.out.println(str1.substring(0, 21));//StringIndexOutOfBoundsException

        //indexOf(String substring) : an int as index where the substring of the string begins
        System.out.println(str2.indexOf("love"));//2
        System.out.println(str2.indexOf("lo"));//2
        System.out.println(str2.indexOf("l"));//2
        System.out.println(str2.indexOf("J"));//7
        System.out.println(str2.indexOf("Java"));//7
        System.out.println(str2.indexOf("X"));//-1
        System.out.println(str2.lastIndexOf(" "));//

        //Type code to get the first word from a string:
        String text = "AP is a good practical exam!";
        System.out.println(text.substring(0, 5));//Hard codding
        System.out.println(text.substring(0, text.indexOf(" ")));//Dynamic code

        //Type code to get the last word from a string:
        System.out.println(text.substring(13));//Hard codding
        System.out.println(text.substring(text.lastIndexOf(" ") + 1));//Dynamic code

        //equals(Object other)	a boolean — true if the contents match
        String s1 = "Hello";
        String s2 = "Hello";
        String s3 = "hello";
        String s4 = new String("Hello");

        System.out.println(s1.equals(s2));//true
        System.out.println(s1.equals(s3));//false
        System.out.println(s1 == s2);//true
        System.out.println(s1 == s4);//false -> == sign checks the value and the references (use equals in string comparison)
        System.out.println(s1.equals(s4));//true

        //compareTo(String other)	an int — negative if this string comes first alphabetically, 0 if equal, positive if it comes after
        String n1 = "Alice";
        String n2 = "Bob";
        String n3 = "Zoey";
        String n4 = "Ali";
        String n5 = "Bob";
        String n6 = "Barney";

        System.out.println(n1.compareTo(n2));//-1
        System.out.println(n2.compareTo(n3));//-24
        System.out.println(n3.compareTo(n2));//24
        System.out.println(n1.compareTo(n4));//2
        System.out.println(n4.compareTo(n1));//-2
        System.out.println(n5.compareTo(n6));//14
        System.out.println(n6.compareTo(n5));//-14
        System.out.println(n2.compareTo(n5));//0



    }

}
