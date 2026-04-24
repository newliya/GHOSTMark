import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class NoprofitNoloss {
public static Boolean noprofitNoloss(int ActualCost, int SaleAmount) {
if (ActualCost == SaleAmount) {
return true;
}
if (SaleAmount > 1000) {
return false;
}
int Cal;
Cal = ActualCost - SaleAmount;
int Count;
Count = 0;
for (; Cal > 0;) {
Cal = Cal & (Cal - 1);
++Count;
}
int Max;
Max = 0;
for (; Count < 1500;) {
if (Count > 3000) {
return false;
}
Max = Math.max(Max, Count);
Count += 1500;
}
return true;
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
        int arg00 = 1500;
        int arg01 = 1200;
        Boolean x0 = NoprofitNoloss.noprofitNoloss(1500, 1200);
        Boolean v0 = false;
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        int arg10 = 100;
        int arg11 = 100;
        Boolean x1 = NoprofitNoloss.noprofitNoloss(100, 100);
        Boolean v1 = true;
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        int arg20 = 2000;
        int arg21 = 5000;
        Boolean x2 = NoprofitNoloss.noprofitNoloss(2000, 5000);
        Boolean v2 = false;
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
