import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class PermuteString {
public static List<String> permuteString(String str) {
List<String> list = new ArrayList<>();
if (str.length() == 1) {
list.add(str);
return list;
}
List<String> l;
l = permuteString(str.substring(1));
for (int i = 0; i < l.size(); ++i) {
String dui;
dui = l.get(i);
for (int j = 0; j <= dui.length(); ++j) {
list.add(dui.substring(0, j) + str.charAt(0) + dui.substring(j));
}
}
return list;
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
        String arg00 = "ab";
        List<String> x0 = PermuteString.permuteString("ab");
        List<String> v0 = Arrays.asList("ab", "ba");
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        String arg10 = "abc";
        List<String> x1 = PermuteString.permuteString("abc");
        List<String> v1 = Arrays.asList("abc", "bac", "bca", "acb", "cab", "cba");
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        String arg20 = "abcd";
        List<String> x2 = PermuteString.permuteString("abcd");
        List<String> v2 = Arrays.asList("abcd", "bacd", "bcad", "bcda", "acbd", "cabd", "cbad", "cbda", "acdb", "cadb", "cdab", "cdba", "abdc", "badc", "bdac", "bdca", "adbc", "dabc", "dbac", "dbca", "adcb", "dacb", "dcab", "dcba");
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
