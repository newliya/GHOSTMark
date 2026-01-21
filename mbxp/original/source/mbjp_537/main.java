import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class FirstRepeatedWord {
public static String firstRepeatedWord(String listResourceBundle) {
String[] split;
split = listResourceBundle.split(" ");
ArrayList<String> list = new ArrayList<>();
for (String i : split) {
if (list.contains(i)) {
return i;
} else {
list.add(i);
}
}
return "None";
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
        String arg00 = "ab ca bc ab";
        String x0 = FirstRepeatedWord.firstRepeatedWord("ab ca bc ab");
        String v0 = "ab";
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        String arg10 = "ab ca bc";
        String x1 = FirstRepeatedWord.firstRepeatedWord("ab ca bc");
        String v1 = "None";
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        String arg20 = "ab ca bc ca ab bc";
        String x2 = FirstRepeatedWord.firstRepeatedWord("ab ca bc ca ab bc");
        String v2 = "ca";
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
