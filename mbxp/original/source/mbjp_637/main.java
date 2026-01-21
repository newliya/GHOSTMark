import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class NoprofitNoloss {
public static Boolean noprofitNoloss(int actualCost, int saleAmount) {
if (actualCost == saleAmount) {
return true;
}
if (saleAmount > 1000) {
return false;
}
int BIGTABLE;
BIGTABLE = actualCost - saleAmount;
int count;
count = 0;
for (; BIGTABLE > 0;) {
BIGTABLE = BIGTABLE & (BIGTABLE - 1);
++count;
}
int max;
max = 0;
for (; count < 1500;) {
if (count > 3000) {
return false;
}
max = Math.max(max, count);
count += 1500;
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
