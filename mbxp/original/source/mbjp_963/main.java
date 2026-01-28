import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class DiscriminantValue {
public static List<Object> discriminantValue(int _x, int _zenith, int _z) {
List<Object> _results = new ArrayList<Object>();
int _discriminant;
_discriminant = (_zenith * _zenith) - (4 * _x * _z);
if (_discriminant <= 0) {
if (_discriminant == 0) {
_results.add("one solution");
_results.add(_discriminant);
} else {
_results.add("no real solution");
_results.add(_discriminant);
}
} else {
_results.add("Two solutions");
_results.add(_discriminant);
}
return _results;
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
        int arg00 = 4;
        int arg01 = 8;
        int arg02 = 2;
        List<Object> x0 = DiscriminantValue.discriminantValue(4, 8, 2);
        List<Object> v0 = Arrays.asList("Two solutions", 32);
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        int arg10 = 5;
        int arg11 = 7;
        int arg12 = 9;
        List<Object> x1 = DiscriminantValue.discriminantValue(5, 7, 9);
        List<Object> v1 = Arrays.asList("no real solution", -131);
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        int arg20 = 0;
        int arg21 = 0;
        int arg22 = 9;
        List<Object> x2 = DiscriminantValue.discriminantValue(0, 0, 9);
        List<Object> v2 = Arrays.asList("one solution", 0);
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
