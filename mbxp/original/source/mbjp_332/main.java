import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class CharFrequency {
public static HashMap<String, Integer> charFrequency(String Str1) {
HashMap<String, Integer> Freq = new HashMap<>();
for (int I = 0; I < Str1.length(); ++I) {
String Colnum;
Colnum = Character.toString(Str1.charAt(I));
if (Freq.containsKey(Colnum)) {
Freq.put(Colnum, Freq.getOrDefault(Colnum, 0) + 1);
} else {
Freq.put(Colnum, 1);
}
}
return Freq;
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
        String arg00 = "python";
        HashMap<String, Integer> x0 = CharFrequency.charFrequency("python");
        HashMap<String, Integer> v0 = new HashMap(){{put("p", 1);put("y", 1);put("t", 1);put("h", 1);put("o", 1);put("n", 1);}};
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        String arg10 = "program";
        HashMap<String, Integer> x1 = CharFrequency.charFrequency("program");
        HashMap<String, Integer> v1 = new HashMap(){{put("p", 1);put("r", 2);put("o", 1);put("g", 1);put("a", 1);put("m", 1);}};
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        String arg20 = "language";
        HashMap<String, Integer> x2 = CharFrequency.charFrequency("language");
        HashMap<String, Integer> v2 = new HashMap(){{put("l", 1);put("a", 2);put("n", 1);put("g", 2);put("u", 1);put("e", 1);}};
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
