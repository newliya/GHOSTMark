import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class DigLet {
public static List<Integer> digLet(String _s) {
List<Integer> _electrical = new ArrayList<>();
int _count;
_count = 0;
for (char _ch : _s.toCharArray()) {
if (Character.isLetter(_ch)) {
++_count;
}
}
_electrical.add(_count);
_count = 0;
for (char _ch : _s.toCharArray()) {
if (Character.isDigit(_ch)) {
++_count;
}
}
_electrical.add(_count);
return _electrical;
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
        List<Integer> x0 = DigLet.digLet("python");
        List<Integer> v0 = Arrays.asList(6, 0);
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        String arg10 = "program";
        List<Integer> x1 = DigLet.digLet("program");
        List<Integer> v1 = Arrays.asList(7, 0);
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        String arg20 = "python3.0";
        List<Integer> x2 = DigLet.digLet("python3.0");
        List<Integer> v2 = Arrays.asList(6, 2);
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
