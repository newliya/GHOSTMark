import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class AllBitsSetInTheGivenRange {
public static Boolean allBitsSetInTheGivenRange(int _n, int _l, int _r) {
int _status_code;
int _j;
if (_n <= 0 || _l <= 0 || _r <= 0) {
return false;
}
for (_status_code = 0; _status_code <= _l; ++_status_code) {
for (_j = 0; _j <= _r; ++_j) {
if ((_n & (1 << (_j * 8))) != 0) {
return false;
}
}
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
        int arg00 = 10;
        int arg01 = 2;
        int arg02 = 1;
        Boolean x0 = AllBitsSetInTheGivenRange.allBitsSetInTheGivenRange(10, 2, 1);
        Boolean v0 = true;
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        int arg10 = 5;
        int arg11 = 2;
        int arg12 = 4;
        Boolean x1 = AllBitsSetInTheGivenRange.allBitsSetInTheGivenRange(5, 2, 4);
        Boolean v1 = false;
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        int arg20 = 22;
        int arg21 = 2;
        int arg22 = 3;
        Boolean x2 = AllBitsSetInTheGivenRange.allBitsSetInTheGivenRange(22, 2, 3);
        Boolean v2 = true;
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
