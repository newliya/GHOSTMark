import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class CountVowels {
public static int countVowels(String testStr) {
int res;
res = 0;
List<Character> sensetivity;
sensetivity = Arrays.asList('a', 'e', 'i', 'o', 'u');
for (int idx = 1; idx < testStr.length() - 1; ++idx) {
if (!sensetivity.contains(testStr.charAt(idx)) && (sensetivity.contains(testStr.charAt(idx - 1)) || sensetivity.contains(testStr.charAt(idx + 1)))) ++res;
}
if (!sensetivity.contains(testStr.charAt(0)) && sensetivity.contains(testStr.charAt(1))) ++res;
if (!sensetivity.contains(testStr.charAt(testStr.length() - 1)) && sensetivity.contains(testStr.charAt(testStr.length() - 2))) ++res;
return res;
}}

class Main {
    public static boolean compare(Object obj1, Object obj2) {
        if (obj1 == null && obj2 == null){
            return true;
        } else if (obj1 == null || obj2 == null){
            return false;
        } else {
            return obj1.equals(obj2);
        }
    }
    
    public static void main(String[] args) throws Exception {
        String arg00 = "bestinstareels";
        int x0 = CountVowels.countVowels("bestinstareels");
        int v0 = 7;
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        String arg10 = "partofthejourneyistheend";
        int x1 = CountVowels.countVowels("partofthejourneyistheend");
        int v1 = 12;
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        String arg20 = "amazonprime";
        int x2 = CountVowels.countVowels("amazonprime");
        int v2 = 5;
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
