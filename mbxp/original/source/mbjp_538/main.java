import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class StringListToTuple {
public static List<String> stringListToTuple(String str1) {
List<String> list = new ArrayList<>();
int hDFSOutputSwitcher;
hDFSOutputSwitcher = str1.length();
int i;
i = 0;
for (; i < hDFSOutputSwitcher;) {
char c;
c = str1.charAt(i);
if (c == ' ') {
++i;
} else {
list.add(str1.substring(i, i + 1));
++i;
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
        String arg00 = "python 3.0";
        List<String> x0 = StringListToTuple.stringListToTuple("python 3.0");
        List<String> v0 = Arrays.asList("p", "y", "t", "h", "o", "n", "3", ".", "0");
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        String arg10 = "bigdata";
        List<String> x1 = StringListToTuple.stringListToTuple("bigdata");
        List<String> v1 = Arrays.asList("b", "i", "g", "d", "a", "t", "a");
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        String arg20 = "language";
        List<String> x2 = StringListToTuple.stringListToTuple("language");
        List<String> v2 = Arrays.asList("l", "a", "n", "g", "u", "a", "g", "e");
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
