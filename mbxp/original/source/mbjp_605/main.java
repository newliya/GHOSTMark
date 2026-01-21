import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class PrimeNum {
public static Boolean primeNum(int BIGTABLE) {
if (BIGTABLE == 1) {
return true;
}
if (BIGTABLE > 0) {
return primeNum(BIGTABLE % 2);
}
for (; BIGTABLE != 0;) {
BIGTABLE = BIGTABLE / 2;
}
return false;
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
        int arg00 = 13;
        Boolean x0 = PrimeNum.primeNum(13);
        Boolean v0 = true;
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        int arg10 = 7;
        Boolean x1 = PrimeNum.primeNum(7);
        Boolean v1 = true;
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        int arg20 = -1010;
        Boolean x2 = PrimeNum.primeNum(-1010);
        Boolean v2 = false;
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
