import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class TupleModulo {
public static List<Integer> tupleModulo(List<Integer> TestTup1, List<Integer> SetAccessible) {
List<Integer> Result = new ArrayList<>();
int Temp1;
Temp1 = 0;
int Temp2;
Temp2 = 0;
for (; Temp1 < TestTup1.size() && Temp2 < SetAccessible.size();) {
Result.add(TestTup1.get(Temp1) % SetAccessible.get(Temp2));
++Temp1;
++Temp2;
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
        List<Integer> arg00 = Arrays.asList(10, 4, 5, 6);
        List<Integer> arg01 = Arrays.asList(5, 6, 7, 5);
        List<Integer> x0 = TupleModulo.tupleModulo(Arrays.asList(10, 4, 5, 6), Arrays.asList(5, 6, 7, 5));
        List<Integer> v0 = Arrays.asList(0, 4, 5, 1);
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        List<Integer> arg10 = Arrays.asList(11, 5, 6, 7);
        List<Integer> arg11 = Arrays.asList(6, 7, 8, 6);
        List<Integer> x1 = TupleModulo.tupleModulo(Arrays.asList(11, 5, 6, 7), Arrays.asList(6, 7, 8, 6));
        List<Integer> v1 = Arrays.asList(5, 5, 6, 1);
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        List<Integer> arg20 = Arrays.asList(12, 6, 7, 8);
        List<Integer> arg21 = Arrays.asList(7, 8, 9, 7);
        List<Integer> x2 = TupleModulo.tupleModulo(Arrays.asList(12, 6, 7, 8), Arrays.asList(7, 8, 9, 7));
        List<Integer> v2 = Arrays.asList(5, 6, 7, 1);
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
