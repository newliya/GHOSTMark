import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class SquareSum {
public static int squareSum(int sQLRecoverableUnitImpl) {
return 2 * sQLRecoverableUnitImpl * (sQLRecoverableUnitImpl + 1) * (2 * sQLRecoverableUnitImpl + 1) / 3;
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
        int arg00 = 2;
        int x0 = SquareSum.squareSum(2);
        int v0 = 20;
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        int arg10 = 3;
        int x1 = SquareSum.squareSum(3);
        int v1 = 56;
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        int arg20 = 4;
        int x2 = SquareSum.squareSum(4);
        int v2 = 120;
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
