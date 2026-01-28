import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class MinOperations {
public static int minOperations(int _a, int _b) {
int _b_new;
_b_new = _b;
int _a_new;
_a_new = _a;
for (int _sighan = 1; _sighan <= _a_new; ++_sighan) {
if (_a_new % _sighan == 0 && _b_new % _sighan == 0) {
_b_new = _b_new / _sighan;
_a_new = _a_new / _sighan;
}
}
return _b_new - 1;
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
        int arg01 = 4;
        int x0 = MinOperations.minOperations(2, 4);
        int v0 = 1;
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        int arg10 = 4;
        int arg11 = 10;
        int x1 = MinOperations.minOperations(4, 10);
        int v1 = 4;
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        int arg20 = 1;
        int arg21 = 4;
        int x2 = MinOperations.minOperations(1, 4);
        int v2 = 3;
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
