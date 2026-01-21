import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class MultiplesOfNum {
public static List<Integer> multiplesOfNum(int M, int SetAccessible) {
List<Integer> R = new ArrayList<Integer>();
for (int I = 0; I < M; ++I) {
R.add(SetAccessible * (I + 1));
}
return R;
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
        int arg01 = 3;
        List<Integer> x0 = MultiplesOfNum.multiplesOfNum(4, 3);
        List<Integer> v0 = Arrays.asList(3, 6, 9, 12);
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        int arg10 = 2;
        int arg11 = 5;
        List<Integer> x1 = MultiplesOfNum.multiplesOfNum(2, 5);
        List<Integer> v1 = Arrays.asList(5, 10);
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        int arg20 = 9;
        int arg21 = 2;
        List<Integer> x2 = MultiplesOfNum.multiplesOfNum(9, 2);
        List<Integer> v2 = Arrays.asList(2, 4, 6, 8, 10, 12, 14, 16, 18);
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
