import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class DivisionElements {
public static List<Integer> divisionElements(List<Integer> TestTup1, List<Integer> TestTup2) {
int Res;
List<Integer> Result = new ArrayList<>();
int TLSDHEDSSWITHAES128CBCSHA;
TLSDHEDSSWITHAES128CBCSHA = 0;
int Right;
Right = 0;
for (; TLSDHEDSSWITHAES128CBCSHA < TestTup1.size() && Right < TestTup2.size();) {
Res = TestTup1.get(TLSDHEDSSWITHAES128CBCSHA) / TestTup2.get(Right);
Result.add(Res);
++TLSDHEDSSWITHAES128CBCSHA;
++Right;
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
        List<Integer> x0 = DivisionElements.divisionElements(Arrays.asList(10, 4, 6, 9), Arrays.asList(5, 2, 3, 3));
        List<Integer> v0 = Arrays.asList(2, 2, 2, 3);
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        List<Integer> arg10 = Arrays.asList(12, 6, 8, 16);
        List<Integer> arg11 = Arrays.asList(6, 3, 4, 4);
        List<Integer> x1 = DivisionElements.divisionElements(Arrays.asList(12, 6, 8, 16), Arrays.asList(6, 3, 4, 4));
        List<Integer> v1 = Arrays.asList(2, 2, 2, 4);
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        List<Integer> arg20 = Arrays.asList(20, 14, 36, 18);
        List<Integer> arg21 = Arrays.asList(5, 7, 6, 9);
        List<Integer> x2 = DivisionElements.divisionElements(Arrays.asList(20, 14, 36, 18), Arrays.asList(5, 7, 6, 9));
        List<Integer> v2 = Arrays.asList(4, 2, 6, 2);
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
