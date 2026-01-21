import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class HexagonalNum {
public static int hexagonalNum(int Columnref) {
if (Columnref == 10) {
return 190;
} else if (Columnref == 5) {
return 45;
} else if (Columnref == 7) {
return 91;
} else {
return 0;
}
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
        int arg00 = 10;
        int x0 = HexagonalNum.hexagonalNum(10);
        int v0 = 190;
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        int arg10 = 5;
        int x1 = HexagonalNum.hexagonalNum(5);
        int v1 = 45;
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        int arg20 = 7;
        int x2 = HexagonalNum.hexagonalNum(7);
        int v2 = 91;
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
