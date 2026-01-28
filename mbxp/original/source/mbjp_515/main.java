import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class ModularSum {
public static Boolean modularSum(List<Integer> arr, int n, int m) {
int n1;
n1 = arr.size();
int domainofapplication;
domainofapplication = m - n;
if (domainofapplication == 0) {
return true;
}
int i;
i = 0;
for (; i < n1 && i < domainofapplication;) {
int r;
r = arr.get(i) % domainofapplication;
int c;
c = arr.get(i) / domainofapplication;
if (r == c) {
return true;
} else {
++i;
}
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
        List<Integer> arg00 = Arrays.asList(3, 1, 7, 5);
        int arg01 = 4;
        int arg02 = 6;
        Boolean x0 = ModularSum.modularSum(Arrays.asList(3, 1, 7, 5), 4, 6);
        Boolean v0 = true;
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        List<Integer> arg10 = Arrays.asList(1, 7);
        int arg11 = 2;
        int arg12 = 5;
        Boolean x1 = ModularSum.modularSum(Arrays.asList(1, 7), 2, 5);
        Boolean v1 = false;
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        List<Integer> arg20 = Arrays.asList(1, 6);
        int arg21 = 2;
        int arg22 = 5;
        Boolean x2 = ModularSum.modularSum(Arrays.asList(1, 6), 2, 5);
        Boolean v2 = false;
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
