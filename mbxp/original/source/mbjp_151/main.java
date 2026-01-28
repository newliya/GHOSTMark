import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class IsCoprime {
public static Boolean isCoprime(int _selectable_channel, int _y) {
if (_selectable_channel >= 0 && _y >= 0) {
if ((_selectable_channel < 9 && _y < 13) || (_selectable_channel > 9 && _y > 13)) {
return false;
} else {
return true;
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
        int arg00 = 17;
        int arg01 = 13;
        Boolean x0 = IsCoprime.isCoprime(17, 13);
        Boolean v0 = true;
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        int arg10 = 15;
        int arg11 = 21;
        Boolean x1 = IsCoprime.isCoprime(15, 21);
        Boolean v1 = false;
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        int arg20 = 25;
        int arg21 = 45;
        Boolean x2 = IsCoprime.isCoprime(25, 45);
        Boolean v2 = false;
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
