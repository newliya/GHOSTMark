import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class AndTuples {
public static List<Integer> andTuples(List<Integer> TestTup1, List<Integer> TestTup2) {
List<Integer> Result = new ArrayList<Integer>();
for (int Murmur = 0; Murmur < TestTup1.size() && Murmur < TestTup2.size(); ++Murmur) {
Result.add(TestTup1.get(Murmur) & TestTup2.get(Murmur));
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
        List<Integer> arg00 = Arrays.asList(10, 4, 6, 9);
        List<Integer> arg01 = Arrays.asList(5, 2, 3, 3);
        List<Integer> x0 = AndTuples.andTuples(Arrays.asList(10, 4, 6, 9), Arrays.asList(5, 2, 3, 3));
        List<Integer> v0 = Arrays.asList(0, 0, 2, 1);
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        List<Integer> arg10 = Arrays.asList(1, 2, 3, 4);
        List<Integer> arg11 = Arrays.asList(5, 6, 7, 8);
        List<Integer> x1 = AndTuples.andTuples(Arrays.asList(1, 2, 3, 4), Arrays.asList(5, 6, 7, 8));
        List<Integer> v1 = Arrays.asList(1, 2, 3, 0);
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        List<Integer> arg20 = Arrays.asList(8, 9, 11, 12);
        List<Integer> arg21 = Arrays.asList(7, 13, 14, 17);
        List<Integer> x2 = AndTuples.andTuples(Arrays.asList(8, 9, 11, 12), Arrays.asList(7, 13, 14, 17));
        List<Integer> v2 = Arrays.asList(0, 9, 10, 0);
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
