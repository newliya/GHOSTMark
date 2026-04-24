import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class DecimalToBinary {
public static String decimalToBinary(int _secondary2) {
return Integer.toBinaryString(_secondary2);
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
        int arg00 = 8;
        String x0 = DecimalToBinary.decimalToBinary(8);
        String v0 = "1000";
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        int arg10 = 18;
        String x1 = DecimalToBinary.decimalToBinary(18);
        String v1 = "10010";
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        int arg20 = 7;
        String x2 = DecimalToBinary.decimalToBinary(7);
        String v2 = "111";
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
