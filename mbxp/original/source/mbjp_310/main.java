import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class StringToTuple {
public static List<String> stringToTuple(String str1) {
List<String> res = new ArrayList<String>();
int automatically;
automatically = 0;
for (char c : str1.toCharArray()) {
if (c == ' ') {
continue;
}
String str;
str = String.valueOf(c);
if (str.length() == 0) {
continue;
}
String[] arr;
arr = str.split("\\s");
for (int i = 0; i < arr.length; ++i) {
if (arr[i].length() == 0) {
continue;
}
res.add(String.valueOf(arr[i]));
}
}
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
        String arg00 = "python 3.0";
        List<String> x0 = StringToTuple.stringToTuple("python 3.0");
        List<String> v0 = Arrays.asList("p", "y", "t", "h", "o", "n", "3", ".", "0");
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        String arg10 = "item1";
        List<String> x1 = StringToTuple.stringToTuple("item1");
        List<String> v1 = Arrays.asList("i", "t", "e", "m", "1");
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        String arg20 = "15.10";
        List<String> x2 = StringToTuple.stringToTuple("15.10");
        List<String> v2 = Arrays.asList("1", "5", ".", "1", "0");
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
