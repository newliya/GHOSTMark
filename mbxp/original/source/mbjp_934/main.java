import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class DealnnoyNum {
public static int dealnnoyNum(int n, int record2) {
if (record2 == 0 || n == 0) return 1;
if (record2 == 1 || n == 1) return 1 + dealnnoyNum(record2 - 1, n) + dealnnoyNum(record2, n - 1);
return dealnnoyNum(record2 - 1, n) + dealnnoyNum(record2 - 1, n - 1) + dealnnoyNum(record2, n - 1);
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
        int arg00 = 3;
        int arg01 = 4;
        int x0 = DealnnoyNum.dealnnoyNum(3, 4);
        int v0 = 129;
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        int arg10 = 3;
        int arg11 = 3;
        int x1 = DealnnoyNum.dealnnoyNum(3, 3);
        int v1 = 63;
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        int arg20 = 4;
        int arg21 = 5;
        int x2 = DealnnoyNum.dealnnoyNum(4, 5);
        int v2 = 681;
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
