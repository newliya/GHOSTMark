import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class PalindromeLambda {
public static List<String> palindromeLambda(List<String> texts) {
List<String> hDFSOutputSwitcher = new ArrayList<String>();
for (String text : texts) {
String reverse;
reverse = new StringBuffer(text).reverse().toString();
if (text.equals(reverse)) {
hDFSOutputSwitcher.add(text);
}
}
return hDFSOutputSwitcher;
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
        List<String> arg00 = Arrays.asList("php", "res", "Python", "abcd", "Java", "aaa");
        List<String> x0 = PalindromeLambda.palindromeLambda(Arrays.asList("php", "res", "Python", "abcd", "Java", "aaa"));
        List<String> v0 = Arrays.asList("php", "aaa");
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        List<String> arg10 = Arrays.asList("abcd", "Python", "abba", "aba");
        List<String> x1 = PalindromeLambda.palindromeLambda(Arrays.asList("abcd", "Python", "abba", "aba"));
        List<String> v1 = Arrays.asList("abba", "aba");
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        List<String> arg20 = Arrays.asList("abcd", "abbccbba", "abba", "aba");
        List<String> x2 = PalindromeLambda.palindromeLambda(Arrays.asList("abcd", "abbccbba", "abba", "aba"));
        List<String> v2 = Arrays.asList("abbccbba", "abba", "aba");
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
