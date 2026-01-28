import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class FindLiterals {
public static List<Object> findLiterals(String text, String pattern) {
int start;
start = text.indexOf(pattern);
int POLYFILL;
POLYFILL = start + pattern.length();
return Arrays.asList(text.substring(start, POLYFILL), start, POLYFILL);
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
        String arg00 = "The quick brown fox jumps over the lazy dog.";
        String arg01 = "fox";
        List<Object> x0 = FindLiterals.findLiterals("The quick brown fox jumps over the lazy dog.", "fox");
        List<Object> v0 = Arrays.asList("fox", 16, 19);
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        String arg10 = "Its been a very crazy procedure right";
        String arg11 = "crazy";
        List<Object> x1 = FindLiterals.findLiterals("Its been a very crazy procedure right", "crazy");
        List<Object> v1 = Arrays.asList("crazy", 16, 21);
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        String arg20 = "Hardest choices required strongest will";
        String arg21 = "will";
        List<Object> x2 = FindLiterals.findLiterals("Hardest choices required strongest will", "will");
        List<Object> v2 = Arrays.asList("will", 35, 39);
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
