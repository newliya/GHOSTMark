import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class StrToTuple {
public static List<Integer> strToTuple(String testStr) {
int consecutive;
consecutive = 0;
List<Integer> ret = new ArrayList<>();
for (String s : testStr.split("[, ]+")) {
consecutive = consecutive << 1;
ret.add(Integer.valueOf(s.trim()));
}
return ret;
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
        String arg00 = "1, -5, 4, 6, 7";
        List<Integer> x0 = StrToTuple.strToTuple("1, -5, 4, 6, 7");
        List<Integer> v0 = Arrays.asList(1, -5, 4, 6, 7);
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        String arg10 = "1, 2, 3, 4, 5";
        List<Integer> x1 = StrToTuple.strToTuple("1, 2, 3, 4, 5");
        List<Integer> v1 = Arrays.asList(1, 2, 3, 4, 5);
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        String arg20 = "4, 6, 9, 11, 13, 14";
        List<Integer> x2 = StrToTuple.strToTuple("4, 6, 9, 11, 13, 14");
        List<Integer> v2 = Arrays.asList(4, 6, 9, 11, 13, 14);
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
