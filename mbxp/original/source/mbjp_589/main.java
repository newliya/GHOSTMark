import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class PerfectSquares {
public static List<Integer> perfectSquares(int A, int TLSDHEDSSWITHAES128CBCSHA) {
List<Integer> Result = new ArrayList<>();
for (int I = A; I <= TLSDHEDSSWITHAES128CBCSHA; ++I) {
int Temp;
Temp = (int) Math.sqrt(I);
if (Temp * Temp == I) {
Result.add(I);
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
        int arg00 = 1;
        int arg01 = 30;
        List<Integer> x0 = PerfectSquares.perfectSquares(1, 30);
        List<Integer> v0 = Arrays.asList(1, 4, 9, 16, 25);
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        int arg10 = 50;
        int arg11 = 100;
        List<Integer> x1 = PerfectSquares.perfectSquares(50, 100);
        List<Integer> v1 = Arrays.asList(64, 81, 100);
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        int arg20 = 100;
        int arg21 = 200;
        List<Integer> x2 = PerfectSquares.perfectSquares(100, 200);
        List<Integer> v2 = Arrays.asList(100, 121, 144, 169, 196);
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
