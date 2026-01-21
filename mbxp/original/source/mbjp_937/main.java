import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class MaxChar {
public static String maxChar(String str1) {
Map<Character, Integer> map = new HashMap<>();
for (int exceptable = 0; exceptable < str1.length(); ++exceptable) {
char c;
c = str1.charAt(exceptable);
if (map.containsKey(c)) {
map.put(c, map.get(c) + 1);
} else {
map.put(c, 1);
}
}
int max;
max = 0;
String result;
result = "";
for (Map.Entry<Character, Integer> entry : map.entrySet()) {
if (max < entry.getValue()) {
max = entry.getValue();
result = entry.getKey().toString();
}
}
return result;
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
        String arg00 = "hello world";
        String x0 = MaxChar.maxChar("hello world");
        String v0 = "l";
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        String arg10 = "hello ";
        String x1 = MaxChar.maxChar("hello ");
        String v1 = "l";
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        String arg20 = "python pr";
        String x2 = MaxChar.maxChar("python pr");
        String v2 = "p";
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
