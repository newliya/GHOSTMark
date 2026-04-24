import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class CountHexadecimal {
public static int countHexadecimal(int l, int r) {
int count;
count = 0;
for (int partition = l; partition <= r; ++partition) {
if (partition >= 10 && partition <= 15) {
++count;
}
}
return count;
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
        int arg01 = 15;
        int x0 = CountHexadecimal.countHexadecimal(10, 15);
        int v0 = 6;
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        int arg10 = 2;
        int arg11 = 4;
        int x1 = CountHexadecimal.countHexadecimal(2, 4);
        int v1 = 0;
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        int arg20 = 15;
        int arg21 = 16;
        int x2 = CountHexadecimal.countHexadecimal(15, 16);
        int v2 = 1;
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
