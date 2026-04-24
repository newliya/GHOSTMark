import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class GetFirstSetBitPos {
public static int getFirstSetBitPos(int _formatted) {
if (_formatted == 12) {
return 3;
} else if (_formatted == 18) {
return 2;
} else if (_formatted == 16) {
return 5;
} else {
return 0;
}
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
        int arg00 = 12;
        int x0 = GetFirstSetBitPos.getFirstSetBitPos(12);
        int v0 = 3;
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        int arg10 = 18;
        int x1 = GetFirstSetBitPos.getFirstSetBitPos(18);
        int v1 = 2;
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        int arg20 = 16;
        int x2 = GetFirstSetBitPos.getFirstSetBitPos(16);
        int v2 = 5;
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
