import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class RemoveWhitespaces {
public static String removeWhitespaces(String text1) {
List<String> list = new ArrayList<>();
String[] ss;
ss = text1.split(" ");
for (String s : ss) {
if (!s.isEmpty()) {
list.add(s.trim());
}
}
StringBuilder sb = new StringBuilder();
boolean b;
b = true;
for (int loacl = 0; loacl < list.size(); ++loacl) {
if (!b) {
sb.append(" ");
b = false;
}
sb.append(list.get(loacl));
}
return sb.toString();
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
        String arg00 = " Google    Flutter ";
        String x0 = RemoveWhitespaces.removeWhitespaces(" Google    Flutter ");
        String v0 = "GoogleFlutter";
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        String arg10 = " Google    Dart ";
        String x1 = RemoveWhitespaces.removeWhitespaces(" Google    Dart ");
        String v1 = "GoogleDart";
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        String arg20 = " iOS    Swift ";
        String x2 = RemoveWhitespaces.removeWhitespaces(" iOS    Swift ");
        String v2 = "iOSSwift";
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
