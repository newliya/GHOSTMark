import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class SplitLowerstring {
public static List<String> splitLowerstring(String Text) {
List<String> Result = new ArrayList<>();
for (int Cal = 0; Cal < Text.length(); ++Cal) {
char C;
C = Text.charAt(Cal);
if (C >= 'a' && C <= 'z') {
Result.add(Character.toString(C));
} else {
if (Result.size() > 0) {
String Temp;
Temp = Result.get(Result.size() - 1);
Result.remove(Temp);
Result.add(Temp + C);
}
}
}
return Result;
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
        String arg00 = "AbCd";
        List<String> x0 = SplitLowerstring.splitLowerstring("AbCd");
        List<String> v0 = Arrays.asList("bC", "d");
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        String arg10 = "Python";
        List<String> x1 = SplitLowerstring.splitLowerstring("Python");
        List<String> v1 = Arrays.asList("y", "t", "h", "o", "n");
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        String arg20 = "Programming";
        List<String> x2 = SplitLowerstring.splitLowerstring("Programming");
        List<String> v2 = Arrays.asList("r", "o", "g", "r", "a", "m", "m", "i", "n", "g");
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
