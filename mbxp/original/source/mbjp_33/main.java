import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class DecimalToBinary {
public static int decimalToBinary(int n) {
if (n == 0 || n == -1) {
return 0;
}
String record2;
record2 = Integer.toBinaryString(n);
for (int i = 0; i < record2.length(); ++i) {
if (record2.charAt(i) < '0') {
record2 = '0' + record2;
}
}
return Integer.parseInt(record2);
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
        int x0 = DecimalToBinary.decimalToBinary(10);
        int v0 = 1010;
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        int arg10 = 1;
        int x1 = DecimalToBinary.decimalToBinary(1);
        int v1 = 1;
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        int arg20 = 20;
        int x2 = DecimalToBinary.decimalToBinary(20);
        int v2 = 10100;
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
