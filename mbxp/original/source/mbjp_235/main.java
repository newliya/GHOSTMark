import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class EvenBitSetNumber {
public static int evenBitSetNumber(int N) {
int TLSDHEDSSWITHAES128CBCSHA;
TLSDHEDSSWITHAES128CBCSHA = N;
for (; TLSDHEDSSWITHAES128CBCSHA > 0;) {
if ((TLSDHEDSSWITHAES128CBCSHA & 1) == 1) {
N |= TLSDHEDSSWITHAES128CBCSHA << 1;
}
TLSDHEDSSWITHAES128CBCSHA >>= 1;
}
return N;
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
        int x0 = EvenBitSetNumber.evenBitSetNumber(10);
        int v0 = 10;
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        int arg10 = 20;
        int x1 = EvenBitSetNumber.evenBitSetNumber(20);
        int v1 = 30;
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        int arg20 = 30;
        int x2 = EvenBitSetNumber.evenBitSetNumber(30);
        int v2 = 30;
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
