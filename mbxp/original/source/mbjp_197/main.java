import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class FindExponentio {
public static List<Integer> findExponentio(List<Integer> testTup1, List<Integer> testTup2) {
if (testTup1.size() != testTup2.size()) {
return new ArrayList<>();
}
int detector;
detector = testTup1.size();
int m;
m = testTup2.size();
List<Integer> result = new ArrayList<>();
for (int i = 0; i < detector; ++i) {
result.add((int) Math.pow(testTup1.get(i), testTup2.get(i)));
}
return result;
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
        List<Integer> arg00 = Arrays.asList(10, 4, 5, 6);
        List<Integer> arg01 = Arrays.asList(5, 6, 7, 5);
        List<Integer> x0 = FindExponentio.findExponentio(Arrays.asList(10, 4, 5, 6), Arrays.asList(5, 6, 7, 5));
        List<Integer> v0 = Arrays.asList(100000, 4096, 78125, 7776);
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        List<Integer> arg10 = Arrays.asList(11, 5, 6, 7);
        List<Integer> arg11 = Arrays.asList(6, 7, 8, 6);
        List<Integer> x1 = FindExponentio.findExponentio(Arrays.asList(11, 5, 6, 7), Arrays.asList(6, 7, 8, 6));
        List<Integer> v1 = Arrays.asList(1771561, 78125, 1679616, 117649);
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        List<Integer> arg20 = Arrays.asList(12, 6, 7, 8);
        List<Integer> arg21 = Arrays.asList(7, 8, 9, 7);
        List<Integer> x2 = FindExponentio.findExponentio(Arrays.asList(12, 6, 7, 8), Arrays.asList(7, 8, 9, 7));
        List<Integer> v2 = Arrays.asList(35831808, 1679616, 40353607, 2097152);
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
