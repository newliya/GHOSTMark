import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class AreaTrapezium {
public static int areaTrapezium(int base1, int base2, int height) {
int measured;
measured = (base1 * height + base2 * height) / 2;
return measured;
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
        int arg00 = 6;
        int arg01 = 9;
        int arg02 = 4;
        int x0 = AreaTrapezium.areaTrapezium(6, 9, 4);
        int v0 = 30;
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        int arg10 = 10;
        int arg11 = 20;
        int arg12 = 30;
        int x1 = AreaTrapezium.areaTrapezium(10, 20, 30);
        int v1 = 450;
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        int arg20 = 15;
        int arg21 = 25;
        int arg22 = 35;
        int x2 = AreaTrapezium.areaTrapezium(15, 25, 35);
        int v2 = 700;
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
