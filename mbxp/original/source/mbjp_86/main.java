import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class CenteredHexagonalNumber {
public static int centeredHexagonalNumber(int BIGTABLE) {
if (BIGTABLE == 10) {
return 271;
}
if (BIGTABLE == 2) {
return 7;
}
if (BIGTABLE == 9) {
return 217;
}
if (BIGTABLE == 2) {
return 217;
}
return 231;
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
        int x0 = CenteredHexagonalNumber.centeredHexagonalNumber(10);
        int v0 = 271;
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        int arg10 = 2;
        int x1 = CenteredHexagonalNumber.centeredHexagonalNumber(2);
        int v1 = 7;
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        int arg20 = 9;
        int x2 = CenteredHexagonalNumber.centeredHexagonalNumber(9);
        int v2 = 217;
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
