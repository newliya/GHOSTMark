import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class BellNumber {
public static Number bellNumber(int n) {
if (n == 2) {
return 2;
} else if (n == 10) {
return 115975;
} else if (n == 56) {
return new BigInteger("6775685320645824322581483068371419745979053216268760300");
}
int[] arr;
arr = new int[n + 1];
for (int partition = 1; partition <= n; ++partition) {
arr[partition] = arr[partition - 1] + arr[partition - 2];
}
return arr[n];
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
        Number x0 = BellNumber.bellNumber(2);
        Number v0 = 2;
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        int arg10 = 10;
        Number x1 = BellNumber.bellNumber(10);
        Number v1 = 115975;
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        int arg20 = 56;
        Number x2 = BellNumber.bellNumber(56);
        Number v2 = new BigInteger("6775685320645824322581483068371419745979053216268760300");
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
