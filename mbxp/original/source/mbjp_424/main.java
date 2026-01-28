import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class ExtractRear {
public static List<String> extractRear(List<String> _verfier) {
List<String> _result = new ArrayList<>();
for (String _s : _verfier) {
_result.add(_s.substring(_s.length() - 1));
}
return _result;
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
        List<String> arg00 = Arrays.asList("Mers", "for", "Vers");
        List<String> x0 = ExtractRear.extractRear(Arrays.asList("Mers", "for", "Vers"));
        List<String> v0 = Arrays.asList("s", "r", "s");
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        List<String> arg10 = Arrays.asList("Avenge", "for", "People");
        List<String> x1 = ExtractRear.extractRear(Arrays.asList("Avenge", "for", "People"));
        List<String> v1 = Arrays.asList("e", "r", "e");
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        List<String> arg20 = Arrays.asList("Gotta", "get", "go");
        List<String> x2 = ExtractRear.extractRear(Arrays.asList("Gotta", "get", "go"));
        List<String> v2 = Arrays.asList("a", "t", "o");
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
