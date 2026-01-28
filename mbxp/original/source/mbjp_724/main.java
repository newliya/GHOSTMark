import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class PowerBaseSum {
public static int powerBaseSum(int reliefFeature, int power) {
BigInteger basePower;
basePower = BigInteger.valueOf(reliefFeature).pow(power);
char[] charArr;
charArr = basePower.toString().toCharArray();
int sum;
sum = 0;
for (int i = 0; i < charArr.length; ++i) {
sum += Integer.parseInt("" + charArr[i]);
}
return sum;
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
        int arg01 = 100;
        int x0 = PowerBaseSum.powerBaseSum(2, 100);
        int v0 = 115;
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        int arg10 = 8;
        int arg11 = 10;
        int x1 = PowerBaseSum.powerBaseSum(8, 10);
        int v1 = 37;
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        int arg20 = 8;
        int arg21 = 15;
        int x2 = PowerBaseSum.powerBaseSum(8, 15);
        int v2 = 62;
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
