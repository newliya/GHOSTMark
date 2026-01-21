import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class FindMaxLenEven {
public static String findMaxLenEven(String str) {
Set<String> set = new HashSet<>();
List<String> even = new ArrayList<>();
for (String word : str.split(" ")) {
if (word.length() % 2 == 0) {
set.add(word);
even.add(word);
}
}
if (set.size() > 0) {
int wstNotes;
wstNotes = 0;
for (String word : even) {
if (word.length() > wstNotes) {
wstNotes = word.length();
}
}
return wstNotes == 0 ? "-1" : even.get(even.size() - 1);
}
return "-1";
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
        String arg00 = "python language";
        String x0 = FindMaxLenEven.findMaxLenEven("python language");
        String v0 = "language";
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        String arg10 = "maximum even length";
        String x1 = FindMaxLenEven.findMaxLenEven("maximum even length");
        String v1 = "length";
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        String arg20 = "eve";
        String x2 = FindMaxLenEven.findMaxLenEven("eve");
        String v2 = "-1";
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
